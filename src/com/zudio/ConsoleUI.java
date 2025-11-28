package com.zudio;

public class ConsoleUI {

    public static void frame(String text) {
        String border = "╔" + "═".repeat(text.length() + 4) + "╗";
        String middle = "║  " + text + "  ║";
        String bottom = "╚" + "═".repeat(text.length() + 4) + "╝";

        System.out.println(ConsoleColors.PURPLE + border);
        System.out.println(ConsoleColors.CYAN + middle);
        System.out.println(ConsoleColors.PURPLE + bottom + ConsoleColors.RESET);
    }

    public static void title(String text) {
        System.out.println(ConsoleColors.BLUE + ConsoleColors.BOLD);
        System.out.println(text);
        System.out.println("█".repeat(text.length()));
        System.out.println(ConsoleColors.RESET);
    }

    public static void label(String text) {
        System.out.println(ConsoleColors.YELLOW + "\n===== " + text + " =====" + ConsoleColors.RESET);
    }
}
