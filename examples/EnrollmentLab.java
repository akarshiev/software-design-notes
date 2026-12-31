import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/** A one-process model of the last seat in course 27. Run with Java 17+. */
public class EnrollmentLab {
    enum Result { CONFIRMED, ALREADY_ENROLLED, FULL }

    static final class Course {
        private final int capacity;
        private final Set<String> active = new HashSet<>();

        Course(int capacity) {
            if (capacity < 1) throw new IllegalArgumentException("Positive capacity required");
            this.capacity = capacity;
        }

        synchronized Result enroll(String student) {
            if (student == null || student.isBlank()) throw new IllegalArgumentException("Student required");
            // Check identity first so a retry can report the original seat.
            if (active.contains(student)) return Result.ALREADY_ENROLLED;
            if (active.size() >= capacity) return Result.FULL;
            active.add(student);
            return Result.CONFIRMED;
        }

        synchronized boolean cancel(String student) {
            return active.remove(student);
        }
    }

    public static void main(String[] args) throws Exception {
        var course27 = new Course(1);
        var start = new CountDownLatch(1);
        var workers = Executors.newFixedThreadPool(2);
        try {
            var ali = workers.submit(() -> { start.await(); return course27.enroll("Ali"); });
            var lola = workers.submit(() -> { start.await(); return course27.enroll("Lola"); });
            start.countDown();
            var a = ali.get(5, TimeUnit.SECONDS);
            var b = lola.get(5, TimeUnit.SECONDS);
            if (!(a == Result.CONFIRMED && b == Result.FULL ||
                  b == Result.CONFIRMED && a == Result.FULL)) throw new AssertionError("Last seat");
            var winner = a == Result.CONFIRMED ? "Ali" : "Lola";
            var waiting = a == Result.FULL ? "Ali" : "Lola";
            if (course27.enroll(winner) != Result.ALREADY_ENROLLED) throw new AssertionError("Retry");
            if (!course27.cancel(winner) || course27.cancel(winner)) throw new AssertionError("Cancel");
            if (course27.enroll(waiting) != Result.CONFIRMED) throw new AssertionError("Reopen");
            System.out.println("Course 27: one winner, safe retry, seat released and filled.");
        } finally {
            workers.shutdownNow();
        }
    }
}
