package RPG.enemy;

import RPG.character.Player;
import RPG.combat.Damageable;

public abstract class Enemy extends Damageable {
    public Enemy(double hp) {
        super(hp);
    }

    public abstract void takeTurn(Player player);
}