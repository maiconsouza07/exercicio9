package app;

import app.pizza.*;
import app.rpg.*;
import app.rpg.Character;
import app.util.ConsoleUtils;
import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Main {

    private static final Path OUT_DIR = Paths.get("out");

    public static void main(String[] args) throws Exception {
        Files.createDirectories(OUT_DIR);
        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1) Criar Pizza e gerar Comanda");
            System.out.println("2) Criar Personagem de RPG e gerar Ficha");
            System.out.println("0) Sair");
            int op = ConsoleUtils.readInt("Escolha: ", 0, 2);
            if (op == 0) break;
            switch (op) {
                case 1 -> fluxoPizzaria();
                case 2 -> fluxoRpg();
            }
        }
        System.out.println("Até mais!");
    }

    private static void fluxoPizzaria() throws IOException {
        System.out.println("\nTipos de Pizza:");
        System.out.println("1) Calabresa");
        System.out.println("2) Marguerita");
        System.out.println("3) Personalizada");
        int t = ConsoleUtils.readInt("Escolha: ", 1, 3);

        PizzaType type = switch (t) {
            case 1 -> PizzaType.CALABRESA;
            case 2 -> PizzaType.MARGUERITA;
            default -> PizzaType.PERSONALIZADA;
        };

        List<Ingredient> extras = new ArrayList<>();
        if (type == PizzaType.PERSONALIZADA) {
            System.out.println("Adicione ingredientes extras (0 para finalizar):");
            Ingredient[] values = Ingredient.values();
            for (int i = 0; i < values.length; i++) {
                System.out.printf("%d) %s%n", i + 1, values[i]);
            }
            while (true) {
                int idx = ConsoleUtils.readInt("Ingrediente #: ", 0, values.length);
                if (idx == 0) break;
                extras.add(values[idx - 1]);
            }
        }

        Pizza pizza = PizzaFactory.of(type, extras);
        int numero = new Random().nextInt(9000) + 1000;
        Order order = new Order(numero, pizza);
        String ticket = order.toKitchenTicket();
        System.out.println("\n--- COMANDA ---\n" + ticket);

        String fileName = "comanda_" + numero + "_" + nowStamp() + ".txt";
        Files.writeString(OUT_DIR.resolve(fileName), ticket);
        System.out.println("Salvo em: out/" + fileName);
    }

    private static void fluxoRpg() throws IOException {
        String nome = ConsoleUtils.readString("Nome do personagem: ");
        System.out.println("Raças: 1) HUMANO  2) ELFO  3) ANAO");
        int r = ConsoleUtils.readInt("Escolha: ", 1, 3);
        Race race = Race.values()[r-1];

        System.out.println("Classes: 1) GUERREIRO  2) MAGO  3) LADINO");
        int c = ConsoleUtils.readInt("Escolha: ", 1, 3);
        ClassType clazz = ClassType.values()[c-1];

        int str = ConsoleUtils.readInt("Força (1-20): ", 1, 20);
        int dex = ConsoleUtils.readInt("Destreza (1-20): ", 1, 20);
        int intl = ConsoleUtils.readInt("Inteligência (1-20): ", 1, 20);

        Character ch = CharacterFactory.of(nome, race, clazz, str, dex, intl);
        CharacterSheet sheet = new CharacterSheet(ch);
        String ficha = sheet.render();
        System.out.println("\n--- FICHA ---\n" + ficha);

        String fileName = "ficha_" + nome.replaceAll("\\s+","_") + "_" + nowStamp() + ".txt";
        Files.writeString(OUT_DIR.resolve(fileName), ficha);
        System.out.println("Salvo em: out/" + fileName);
    }

    private static String nowStamp() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
    }
}
