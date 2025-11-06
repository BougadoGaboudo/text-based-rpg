package RPG.character;

import RPG.item.Weapon;

public class Inventory {
    private Weapon weapon;
    private double gold;

    public Weapon getWeapon() {
        return this.weapon;
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    public double getGold() {
        return this.gold;
    }

    public void addGold(double gold) {
        this.gold += gold;
    }

    public boolean removeGold(double gold) {
        if (this.gold >= gold) {
            this.gold -= gold;
            return true;
        }
        return false;
    }
}