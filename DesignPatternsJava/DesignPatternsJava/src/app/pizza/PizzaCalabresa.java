package app.pizza;

public class PizzaCalabresa extends Pizza {
    public PizzaCalabresa() {
        super(PizzaType.CALABRESA);
        ingredients.add(Ingredient.CALABRESA);
        ingredients.add(Ingredient.CEBOLA);
        ingredients.add(Ingredient.AZEITONA);
    }
}
