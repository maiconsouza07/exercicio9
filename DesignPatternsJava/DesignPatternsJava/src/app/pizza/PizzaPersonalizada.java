package app.pizza;

import java.util.List;

public class PizzaPersonalizada extends Pizza {
    public PizzaPersonalizada(List<Ingredient> extras) {
        super(PizzaType.PERSONALIZADA);
        if (extras != null) {
            ingredients.addAll(extras);
        }
    }
}
