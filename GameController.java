package RPG;

import java.util.Scanner;

import RPG.character.Player;
import RPG.combat.CombatManager;
import RPG.enemy.Monster;
import RPG.enemy.Obstacle;
import RPG.item.WeaponStore;
import RPG.world.Map;

public class GameController {
    private Map map;
    private Player player;
    private int playerX;
    private int playerY;
    private Scanner scanner;
    private WeaponStore weaponStore;

    public GameController(Player player, int mapSize, Scanner scanner) {
        this.player = player;
        this.map = new Map(mapSize);
        this.playerX = 0;
        this.playerY = 0;
        this.scanner = scanner;
        this.weaponStore = new WeaponStore();
    }

    public void start() {
        while (true) {
            map.displayMap();
            System.out
                    .println(
                            "\nMove (Z/Q/S/D), 'B' to display your stats (you can also press '0' to ragequit the game)");
            char move = scanner.next().toUpperCase().charAt(0);
            if (move == '0') {
                System.out.println("=== Game over ===");
                break;
            }
            if (move == 'B') {
                player.displayStats();
                continue;
            }
            if (move != 'Z' && move != 'Q' && move != 'S' && move != 'D') {
                System.out.println("Invalid move, you can't do that !");
                continue;
            }

            movePlayer(move);

        }
    }

    private void handleMonster(int newX, int newY) {
        while (true) {
            System.out.println("You bumped into a monster ! Fight or run away ? (F to fight / R to run)");
            char action = scanner.next().toUpperCase().charAt(0);

            if (action == 'F') {
                Monster monster = new Monster(100, 10);
                CombatManager combatManager = new CombatManager(player, monster);
                boolean won = combatManager.startCombat();
                if (won) {
                    map.movePlayerOnMap(playerX, playerY, newX, newY);
                    playerX = newX;
                    playerY = newY;
                }
                break;
            } else if (action == 'R') {
                System.out.println("You ran away from the monster !");
                break;
            } else {
                System.out.println("Invalid choice, you can't do that !");
            }
        }
    }

    private void handleObstacle(int newX, int newY) {
        while (true) {

            System.out.println("You bumped into an obstacle ! Destroy or run away ? (D to destroy / R to run)");
            char action = scanner.next().toUpperCase().charAt(0);

            if (action == 'D') {
                Obstacle obstacle = new Obstacle(50);
                CombatManager combatManager = new CombatManager(player, obstacle);
                boolean won = combatManager.startCombat();
                if (won) {
                    map.movePlayerOnMap(playerX, playerY, newX, newY);
                    playerX = newX;
                    playerY = newY;
                }
                break;
            } else if (action == 'R') {
                System.out.println("You ran away from the obstacle !");
                break;
            } else {
                System.out.println("Invalid choice, you can't do that !");
            }
        }
    }

    private void handleWeaponStore(int newX, int newY) {
        System.out.println("\n=== You found a weapon store ! ===\n");
        weaponStore.displayWeapons();

        while (true) {

            System.out.println("\nBuy a weapon ? (Type 0 to exit / 1 to n -> weapon number)");

            if (!scanner.hasNextInt()) {
                System.out.println("\nInvalid input, please enter a number !");
                scanner.next();
                continue;
            }

            int weaponIndex = scanner.nextInt();

            if (weaponIndex < 0 || weaponIndex > weaponStore.getWeapons().size()) {
                System.out.println("\nInvalid choice, please enter a valid weapon number !");
                continue;
            }
            if (weaponIndex == 0) {
                System.out.println("You left the store.\n");
                break;
            }

            if (weaponStore.buyWeapon(weaponIndex - 1, player)) {
                System.out.println("You now have " + player.getInventory().getWeapon().getName()
                        + " with " + player.getInventory().getWeapon().getDamage() + " damage");
                System.out.println("Gold left : " + player.getInventory().getGold() + "\n");
            }
            break;
        }

        map.movePlayerOnMap(playerX, playerY, newX, newY);
        playerX = newX;
        playerY = newY;
    }

    private boolean movePlayer(char direction) {
        int newX = playerX;
        int newY = playerY;

        switch (direction) {
            case 'Z':
                newY--;
                break;
            case 'Q':
                newX--;
                break;
            case 'S':
                newY++;
                break;
            case 'D':
                newX++;
                break;
            default:
                return false;
        }

        if (newX < 0 || newY < 0 || newX >= map.getSize() || newY >= map.getSize()) {
            System.out.println("You can't move there");
            return false;
        }

        char tile = map.getTile(newX, newY);

        switch (tile) {
            case '.':
                map.movePlayerOnMap(playerX, playerY, newX, newY);
                playerX = newX;
                playerY = newY;
                return true;
            case 'M':
                handleMonster(newX, newY);
                return true;
            case 'O':
                handleObstacle(newX, newY);
                return true;
            case 'S':
                handleWeaponStore(newX, newY);
                return true;
            case 'X':
                System.out.println("You reached the exit !\n=== End of the game ! GG !!! ===");
                System.exit(0);
                return false;
            default:
                System.out.println("You can't move there");
                return false;
        }

    }
}
