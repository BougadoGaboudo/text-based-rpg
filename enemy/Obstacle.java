package RPG.enemy;

import RPG.character.Player;

public class Obstacle extends Enemy {

    public Obstacle(double hp) {
        super(hp);
    }

    @Override
    public void takeDamage(double damage) {
        this.hp -= damage * 0.75; // les dgts sont réduits de 25% sur les obstacles
        if (this.hp < 0) {
            this.hp = 0;
        }
    }

    @Override
    public void takeTurn(Player player) {
        System.out.println("Nothing happened !");
    }

}