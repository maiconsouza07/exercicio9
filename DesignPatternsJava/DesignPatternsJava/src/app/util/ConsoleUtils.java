package app.util;

import java.util.Scanner;

public class ConsoleUtils {
    private static final Scanner SC = new Scanner(System.in);

    public static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int v = Integer.parseInt(SC.nextLine().trim());
                if (v < min || v > max) {
                    System.out.printf("Digite um número entre %d e %d.%n", min, max);
                    continue;
                }
                return v;
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Tente novamente.");
            }
        }
    }

    public static String readString(String prompt) {
        System.out.print(prompt);
        return SC.nextLine();
    }
}
