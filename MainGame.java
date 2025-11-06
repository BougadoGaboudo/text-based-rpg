package RPG;

import java.util.Scanner;

import RPG.character.CharacterCreation;
import RPG.character.Player;

public class MainGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        CharacterCreation characterCreation = new CharacterCreation(scanner);
        Player player = characterCreation.createPlayer();

        GameController game = new GameController(player, 5, scanner);
        game.start();

        scanner.close();
    }
}