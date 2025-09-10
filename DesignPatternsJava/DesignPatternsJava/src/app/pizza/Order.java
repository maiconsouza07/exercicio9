package app.pizza;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.stream.Collectors;

public class Order {
    private final int number;
    private final Pizza pizza;
    private final LocalDateTime createdAt = LocalDateTime.now();

    public Order(int number, Pizza pizza) {
        this.number = number;
        this.pizza = pizza;
    }

    public String toKitchenTicket() {
        String ing = pizza.getIngredients().stream()
                .map(i -> " * " + i.name().toLowerCase().replace('_', ' '))
                .collect(Collectors.joining("\n"));
        return "COMANDA #" + number + "\n"
                + "Tipo: " + pizza.getType() + "\n"
                + "Ingredientes:\n" + ing + "\n"
                + "Horário: " + createdAt.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")) + "\n";
    }
}
