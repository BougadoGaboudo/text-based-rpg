package RPG.combat;

import java.util.Scanner;

import RPG.character.Player;
import RPG.enemy.Enemy;

public class CombatManager {
    private Player player;
    private Enemy enemy;
    private Scanner scanner;

    public CombatManager(Player player, Enemy enemy) {
        this.player = player;
        this.enemy = enemy;
        this.scanner = new Scanner(System.in);
    }

    public boolean startCombat() {
        System.out.println("\n=== Battle started ! ===");

        while (player.isAlive() && enemy.isAlive()) {
            boolean continueBattle = playerTurn();

            if (!continueBattle) {
                System.out.println("=== You ran away from the battle ! ===\n");
                return false;
            }

            if (!enemy.isAlive()) {
                break;
            }
            enemyTurn();
        }

        if (player.isAlive()) {
            System.out.println("\n=== You won the battle! ===\n");
            // Note à moi mm, faudra ajouter un gain d'exp et de gold
            return true;
        } else {
            System.out.println("=== Game over ! ===");
            System.exit(0);
            return false;
        }
    }

    private boolean playerTurn() {
        while (true) {

            System.out.println("\n=== Your turn ! ===\nChoose an action (Type 1 to attack / 2 to run)");
            System.out.println("1. Attack");
            System.out.println("2. Run");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input, please enter a number (1 or 2) !");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    player.attack((Damageable) enemy);
                    return true;
                case 2:
                    return false;
                default:
                    System.out.println("Invalid choice, please enter 1 or 2 !");
            }
        }
    }

    private void enemyTurn() {
        System.out.println("\n=== Enemy's turn ! ===\n");
        enemy.takeTurn(player);
    }
}
