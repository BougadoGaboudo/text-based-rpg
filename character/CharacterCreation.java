package RPG.character;

import java.util.Scanner;

public class CharacterCreation {
    private Scanner scanner;

    public CharacterCreation(Scanner scanner) {
        this.scanner = scanner;
    }

    public Player createPlayer() {
        String name = chooseName();
        Role role = chooseRole();
        Player player = new Player(name, role);
        player.displayStats();
        return player;
    }

    private String chooseName() {
        System.out.println("Choose a name :");
        return scanner.nextLine();
    }

    private Role chooseRole() {
        System.out.println("\nChoose your role :");
        System.out.println("1. Knight");
        System.out.println("2. Sorcerer");

        int roleChoice = 0;
        while (roleChoice != 1 && roleChoice != 2) {
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input, please enter a number (1 or 2) !");
                scanner.next();
                continue;
            }
            roleChoice = scanner.nextInt();
            if (roleChoice != 1 && roleChoice != 2) {
                System.out.println("Invalid choice! Choose a role (Type 1 for Knight / 2 for Sorcerer)");
            }
        }

        return Role.roleChoice(roleChoice);
    }
}