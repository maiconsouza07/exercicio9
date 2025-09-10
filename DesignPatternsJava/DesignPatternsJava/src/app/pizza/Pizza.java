package app.pizza;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public abstract class Pizza {
    private final PizzaType type;
    protected final List<Ingredient> ingredients = new ArrayList<>();

    protected Pizza(PizzaType type) {
        this.type = type;
        ingredients.add(Ingredient.MASSA);
        ingredients.add(Ingredient.MOLHO_TOMATE);
        ingredients.add(Ingredient.QUEIJO_MUSSARELA);
    }

    public PizzaType getType() { return type; }
    public List<Ingredient> getIngredients() { return ingredients; }

    public String describe() {
        String items = ingredients.stream()
                .map(i -> " - " + i.name().toLowerCase().replace('_', ' '))
                .collect(Collectors.joining("\n"));
        return "Pizza: " + type + "\nIngredientes:\n" + items;
    }
}
