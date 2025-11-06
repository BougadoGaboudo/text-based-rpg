package RPG.item;

import java.util.ArrayList;
import java.util.List;

import RPG.character.Inventory;
import RPG.character.Player;

public class WeaponStore {
    private List<Weapon> weapons;

    public WeaponStore() {
        weapons = new ArrayList<>();
        weapons.add(new Sword("Iron Sword", 20, 15));
        weapons.add(new Sword("Diamond Sword", 50, 80));
        weapons.add(new Staff("Iron Staff", 30, 15));
        weapons.add(new Staff("Diamond Staff", 75, 80));
    }

    public void displayWeapons() {
        System.out.println("/ Weapon Store \\\n");
        for (int i = 0; i < weapons.size(); i++) {
            Weapon w = weapons.get(i);
            System.out.println(
                    (i + 1) + " : " + w.getName() + " | Damage : " + w.getDamage() + " | Price : " + w.getPrice());

        }
    }

    public boolean buyWeapon(int index, Player player) {
        if (index < 0 || index >= weapons.size()) {
            System.out.println("Invalid weapon index");
            return false;
        }
        Weapon w = weapons.get(index);
        double price = w.getPrice();

        Inventory inventory = player.getInventory();
        if (inventory.removeGold(price)) {
            inventory.setWeapon(w);
            System.out.println("\n=== You bought " + w.getName() + " for " + price + " gold ! ===");
            return true;
        } else {
            System.out.println("You don't have enough gold");
            return false;
        }
    }

    public List<Weapon> getWeapons() {
        return this.weapons;
    }
}