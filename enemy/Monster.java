package RPG.enemy;

import RPG.character.Player;
import RPG.combat.Attacker;
import RPG.combat.Damageable;

public class Monster extends Enemy implements Attacker {

    private double attack;

    public Monster(double hp, double attack) {
        super(hp);
        this.attack = attack;
    }

    @Override
    public void takeDamage(double damage) {
        this.hp -= damage;
        if (this.hp < 0) {
            this.hp = 0;
        }
    }

    @Override
    public void attack(Damageable target) {
        double damage = this.attack;
        target.takeDamage(damage);
        if (!target.isAlive()) {
            System.out.println("\nYou died...\n");
        } else {
            System.out.println("It hurts but you still have " + target.getHp() + " HP left");
        }
    }

    @Override
    public void takeTurn(Player player) {
        System.out.println("The monster attacked !");
        attack(player);
    }
}