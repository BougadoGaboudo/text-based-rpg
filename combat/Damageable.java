package RPG.combat;

public abstract class Damageable {
    protected double hp;

    public Damageable(double hp) {
        this.hp = hp;
    }

    public double getHp() {
        return this.hp;
    }

    public abstract void takeDamage(double damage);

    public boolean isAlive() {
        return this.hp > 0;
    };

}