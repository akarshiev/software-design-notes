import java.util.*;
import java.util.function.Consumer;

/** JDK 17+. Each nested type is a teaching example. */
public class DesignExamples {
    // Encapsulation protects invariants through domain operations.
    static final class Stock {
        private int quantity;
        void receive(int n) {
            if (n <= 0) throw new IllegalArgumentException("positive quantity required");
            quantity = Math.addExact(quantity, n);
        }
        void ship(int n) {
            if (n <= 0 || n > quantity) throw new IllegalArgumentException("invalid shipment");
            quantity -= n;
        }
        int quantity() { return quantity; }
    }
    // SRP, OCP, DIP, Strategy: separate pricing from persistence.
    interface Pricing { int total(int minorUnits); }
    interface ReceiptStore { void save(int total); }
    static final class Checkout {
        private final Pricing pricing;
        private final ReceiptStore store;
        Checkout(Pricing pricing, ReceiptStore store) {
            this.pricing = pricing; this.store = store;
        }
        int pay(int amount) {
            if (amount < 0) throw new IllegalArgumentException("negative amount");
            int total = pricing.total(amount);
            store.save(total);
            return total;
        }
    }
    // ISP/LSP: movement does not imply the ability to fly.
    interface Movable { String move(); }
    interface Flying extends Movable { String fly(); }
    record Bicycle() implements Movable { public String move() { return "ride"; } }
    enum Config { INSTANCE; public String mode() { return "demo"; } }
    // Factory Method and Template Method.
    interface Document { String render(); }
    static abstract class Exporter {
        abstract Document create();
        final String export() { return "export:" + create().render(); }
    }
    static final class TextExporter extends Exporter {
        Document create() { return () -> "text"; }
    }
    interface Celsius { double read(); }
    record LegacySensor(double fahrenheit) {}
    record SensorAdapter(LegacySensor sensor) implements Celsius {
        public double read() { return (sensor.fahrenheit() - 32) * 5 / 9; }
    }
    interface Node { int size(); }
    record Leaf(int size) implements Node {
        Leaf { if (size < 0) throw new IllegalArgumentException(); }
    }
    // Immutable child lists model an acyclic tree in this example.
    record Folder(List<Node> children) implements Node {
        Folder { children = List.copyOf(children); }
        public int size() { return children.stream().mapToInt(Node::size).reduce(0, Math::addExact); }
    }
    interface Text { String value(); }
    record Plain(String value) implements Text {}
    record Bold(Text inner) implements Text {
        public String value() { return "<b>" + inner.value() + "</b>"; }
    }
    // Proxy: single-threaded demo, not a thread-safe cache.
    static final class LazyText implements Text {
        private Text real;
        int loads;
        public String value() {
            if (real == null) { real = new Plain("loaded"); loads++; }
            return real.value();
        }
    }
    // Observer: iterate over a snapshot; listener exceptions propagate.
    static final class News {
        final List<Consumer<String>> listeners = new ArrayList<>();
        void subscribe(Consumer<String> listener) { listeners.add(listener); }
        void unsubscribe(Consumer<String> listener) { listeners.remove(listener); }
        void publish(String text) {
            for (var listener : List.copyOf(listeners)) listener.accept(text);
        }
    }
    // Command: undo requires the exact state produced by execute.
    static final class Append {
        final StringBuilder target; final String text;
        String before; boolean executed;
        Append(StringBuilder target, String text) { this.target = target; this.text = text; }
        void execute() {
            if (executed) throw new IllegalStateException();
            before = target.toString(); target.append(text); executed = true;
        }
        void undo() {
            if (!executed || !target.toString().equals(before + text))
                throw new IllegalStateException("undo requires reverse order");
            target.setLength(0); target.append(before); executed = false;
        }
    }
    // State: an enum is enough for a small state machine.
    enum OrderState {
        NEW, PAID, SHIPPED;
        OrderState pay() {
            if (this != NEW) throw new IllegalStateException();
            return PAID;
        }
    }
    // Chain: the first matching handler processes the request.
    record Handler(int limit, Handler next) {
        String handle(int level) {
            if (level <= limit) return "handled:" + limit;
            return next == null ? "unhandled" : next.handle(level);
        }
    }
    // Flyweight: share immutable intrinsic state only.
    record Icon(String kind) {}
    static final class Icons {
        final Map<String, Icon> cache = new HashMap<>();
        Icon get(String kind) { return cache.computeIfAbsent(kind, Icon::new); }
    }
    // Facade: simplify access to a subsystem.
    record ExportFacade(Exporter exporter, ReceiptStore audit) {
        String run() { String result = exporter.export(); audit.save(result.length()); return result; }
    }
    static void check(boolean ok) { if (!ok) throw new AssertionError(); }
    public static void main(String[] args) {
        Stock stock = new Stock(); stock.receive(3); stock.ship(1); check(stock.quantity() == 2);
        try { stock.ship(9); throw new AssertionError(); }
        catch (IllegalArgumentException expected) { check(stock.quantity() == 2); }
        List<Integer> saved = new ArrayList<>();
        check(new Checkout(n -> n - n / 10, saved::add).pay(100) == 90);
        check(saved.equals(List.of(90)));
        check(new Bicycle().move().equals("ride"));
        check(Config.INSTANCE == Config.INSTANCE);
        check(new TextExporter().export().equals("export:text"));
        check(new SensorAdapter(new LegacySensor(32)).read() == 0);
        check(new Folder(List.of(new Leaf(10), new Folder(List.of(new Leaf(20))))).size() == 30);
        check(new Bold(new Plain("hi")).value().equals("<b>hi</b>"));
        LazyText lazy = new LazyText(); check(lazy.loads == 0); lazy.value(); lazy.value(); check(lazy.loads == 1);
        News news = new News(); List<String> received = new ArrayList<>();
        Consumer<String> listener = received::add;
        news.subscribe(listener); news.publish("a"); news.unsubscribe(listener); news.publish("b");
        check(received.equals(List.of("a")));
        StringBuilder text = new StringBuilder(); Append command = new Append(text, "hello");
        command.execute(); check(text.toString().equals("hello")); command.undo(); check(text.isEmpty());
        check(OrderState.NEW.pay() == OrderState.PAID);
        check(new Handler(1, new Handler(3, null)).handle(2).equals("handled:3"));
        Icons icons = new Icons(); check(icons.get("pin") == icons.get("pin"));
        check(new ExportFacade(new TextExporter(), saved::add).run().equals("export:text"));
        System.out.println("All design example checks passed.");
    }
}
