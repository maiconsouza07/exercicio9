package app.pizza;

public class PizzaMarguerita extends Pizza {
    public PizzaMarguerita() {
        super(PizzaType.MARGUERITA);
        ingredients.add(Ingredient.TOMATE_FATIADO);
        ingredients.add(Ingredient.MANJERICAO);
    }
}
