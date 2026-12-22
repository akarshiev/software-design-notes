import java.util.List;

/** Boundary and failure checks. Run after compiling both example files. */
public class DesignExamplesChecks {
    static void expect(Class<? extends Throwable> type, Runnable action) {
        try { action.run(); }
        catch (Throwable error) {
            if (type.isInstance(error)) return;
            throw new AssertionError("Unexpected exception", error);
        }
        throw new AssertionError("Expected " + type.getSimpleName());
    }
    public static void main(String[] args) {
        var stock = new DesignExamples.Stock();
        expect(IllegalArgumentException.class, () -> stock.receive(0));
        stock.receive(Integer.MAX_VALUE);
        expect(ArithmeticException.class, () -> stock.receive(1));
        DesignExamples.check(stock.quantity() == Integer.MAX_VALUE);
        expect(IllegalArgumentException.class, () -> stock.ship(-1));
        DesignExamples.check(stock.quantity() == Integer.MAX_VALUE);
        DesignExamples.check(new DesignExamples.Folder(List.of()).size() == 0);
        expect(ArithmeticException.class, () -> new DesignExamples.Folder(
                List.of(new DesignExamples.Leaf(Integer.MAX_VALUE), new DesignExamples.Leaf(1))).size());
        expect(IllegalArgumentException.class, () -> new DesignExamples.Leaf(-1));
        DesignExamples.check(new DesignExamples.SensorAdapter(new DesignExamples.LegacySensor(212)).read() == 100);
        var text = new StringBuilder("base");
        var first = new DesignExamples.Append(text, "a");
        var second = new DesignExamples.Append(text, "b");
        expect(IllegalStateException.class, first::undo);
        first.execute(); second.execute();
        expect(IllegalStateException.class, first::undo);
        DesignExamples.check(text.toString().equals("baseab"));
        second.undo(); first.undo();
        DesignExamples.check(text.toString().equals("base"));
        first.execute(); text.setLength(0);
        expect(IllegalStateException.class, first::undo);
        DesignExamples.check(text.isEmpty());
        expect(IllegalStateException.class, () -> DesignExamples.OrderState.PAID.pay());
        var handler = new DesignExamples.Handler(1, null);
        DesignExamples.check(handler.handle(2).equals("unhandled"));
        var icons = new DesignExamples.Icons();
        DesignExamples.check(icons.get("a") != icons.get("b"));
        System.out.println("Boundary and failure checks passed.");
    }
}
