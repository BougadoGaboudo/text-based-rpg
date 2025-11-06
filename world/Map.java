package RPG.world;

import java.util.Random;

public class Map {
    private char[][] map;
    private int size;
    private Random random;

    public Map(int size) {
        this.size = size;
        this.map = new char[size][size];
        this.random = new Random();
        initializeMap();
    }

    public int getSize() {
        return this.size;
    }

    public char getTile(int x, int y) {
        return this.map[y][x];
    }

    private void initializeMap() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                map[i][j] = '.';
            }
        }

        map[0][0] = 'P'; // position du joueur
        map[size - 1][size - 1] = 'X'; // sortie

        int storeX = random.nextInt(size);
        int storeY = random.nextInt(size);
        while (map[storeY][storeX] != '.') {
            storeX = random.nextInt(size);
            storeY = random.nextInt(size);
        }
        map[storeY][storeX] = 'S'; // position du magasin

        for (int i = 0; i < size * 2; i++) {
            int x = random.nextInt(size);
            int y = random.nextInt(size);
            if (map[y][x] == '.') {
                map[y][x] = (random.nextBoolean()) ? 'M' : 'O'; // position des monstres / obstacles
            }
        }
    }

    public void displayMap() {
        System.out.println("Legend : P = player (you) / M = monster / O = obstacle / S = weapon store / X = exit\n");
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(map[i][j] + " ");
            }
            System.out.println();
        }
    }

    public void movePlayerOnMap(int oldX, int oldY, int newX, int newY) {
        map[oldY][oldX] = '.'; // l'ancienne position du joueur est "vide"
        map[newY][newX] = 'P';
    }
}