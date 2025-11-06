package RPG.item;

public abstract class Weapon {
    private String name;
    private double damage;
    private double price;

    public Weapon(String name, double damage, double price) {
        this.name = name;
        this.damage = damage;
        this.price = price;
    }

    public String getName() {
        return this.name;
    }

    public double getDamage() {
        return this.damage;
    }

    public double getPrice() {
        return this.price;
    }
}