package RPG.character;

import RPG.item.Staff;
import RPG.item.Sword;
import RPG.item.Weapon;

public class Role {
    private String name;
    private Weapon weapon;
    private double baseHp;
    private double baseMana;
    private double damageModifier;

    public Role(String name, Weapon weapon, double baseHp, double baseMana, double damageModifier) {
        this.name = name;
        this.weapon = weapon;
        this.baseHp = baseHp;
        this.baseMana = baseMana;
        this.damageModifier = damageModifier;
    }

    public String getName() {
        return this.name;
    }

    public Weapon getWeapon() {
        return this.weapon;
    }

    public double getBaseHp() {
        return this.baseHp;
    }

    public double getBaseMana() {
        return this.baseMana;
    }

    public double getDamageModifier() {
        return this.damageModifier;
    }

    public static Role createKnight() {
        Weapon sword = new Sword("Novice Sword", 10, 0);
        return new Role("Knight", sword, 250, 100, 0.9);
    }

    public static Role createSorcerer() {
        Weapon staff = new Staff("Novice Staff", 15, 0);
        return new Role("Sorcerer", staff, 150, 200, 1.1);
    }

    public static Role roleChoice(int choice) {
        switch (choice) {
            case 1:
                return createKnight();
            case 2:
                return createSorcerer();
            default:
                return createKnight();
        }
    }
}