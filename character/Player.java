package RPG.character;

import RPG.combat.Attacker;
import RPG.combat.Damageable;

public class Player extends Damageable implements Attacker {
    private String name;
    private Role role;
    private int level;
    private double mana;
    private double xp;
    private Inventory inventory;

    public Player(String name, Role role) {
        super(role.getBaseHp());
        this.name = name;
        this.role = role;
        this.level = 1;
        this.mana = role.getBaseMana();
        this.xp = 0;
        this.inventory = new Inventory();
        this.inventory.setWeapon(role.getWeapon());
        this.inventory.addGold(100);
    }

    public String getName() {
        return this.name;
    }

    public Role getRole() {
        return this.role;
    }

    public int getLevel() {
        return this.level;
    }

    public double getHp() {
        return this.hp;
    }

    public double getMana() {
        return this.mana;
    }

    public double getXp() {
        return this.xp;
    }

    public Inventory getInventory() {
        return this.inventory;
    }

    @Override
    public void takeDamage(double damage) {
        // 1.0 les dgts subis sont normaux / 0.75 les dgts subis sont réduits de 25% /
        // 1.25 les dgts subis sont augmentés de 25%
        this.hp -= damage * role.getDamageModifier();
        if (this.hp < 0) {
            this.hp = 0;
        }
    }

    @Override
    public void attack(Damageable target) {
        double damage = this.inventory.getWeapon().getDamage();
        target.takeDamage(damage);
        if (!target.isAlive()) {
            System.out.println("The target has been slained !");
        } else {
            System.out.println("You attacked !\nThe target still has " + target.getHp() + " HP left");
        }
    }

    public void displayStats() {
        System.out.println("\n=== Character sheet ===\n");
        System.out.println("Name : " + this.name);
        System.out.println("Role : " + this.role.getName());
        System.out.println("Lv : " + this.level);
        System.out.println("HP : " + this.hp);
        System.out.println("Mana : " + this.mana);
        System.out.println("XP : " + this.xp);
        System.out.println("Gold : " + this.inventory.getGold());
        System.out.println("Weapon : " + this.inventory.getWeapon().getName() + " with "
                + this.inventory.getWeapon().getDamage() + " damage\n");
    }
}