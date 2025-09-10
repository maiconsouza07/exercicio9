package app.pizza;

import java.util.ArrayList;
import java.util.List;

public class PizzaFactory {
    public static Pizza of(PizzaType type, List<Ingredient> extras) {
        return switch (type) {
            case CALABRESA -> new PizzaCalabresa();
            case MARGUERITA -> new PizzaMarguerita();
            case PERSONALIZADA -> new PizzaPersonalizada(extras == null ? new ArrayList<>() : extras);
        };
    }
}
