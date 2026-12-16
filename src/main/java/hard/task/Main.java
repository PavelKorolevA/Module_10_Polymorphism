package hard.task;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        Hero[] heroes = {new Knight(), new Guardian()};
        Hero[] villains = {new Sorcerer(), new Warlord()};
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("1 — Рыцарь, 2 — Страж: ");
                if (!scanner.hasNextLine()) {
                    return;
                }
                String choice = scanner.nextLine().strip();
                Hero selected = switch (choice) {
                    case "1" -> heroes[0];
                    case "2" -> heroes[1];
                    default -> null;
                };
                if (selected == null) {
                    System.out.println("Введите 1 или 2.");
                    continue;
                }
                Hero villain = villains[random.nextInt(villains.length)];
                System.out.println("Противник: " + villain.getName());
                Hero winner = new Duel(random).fight(selected, villain);
                System.out.println("Победитель: " + winner.getName());
                return;
            }
        }
    }
}
