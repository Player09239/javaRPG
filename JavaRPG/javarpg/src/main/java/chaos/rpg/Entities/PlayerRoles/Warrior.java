package chaos.rpg.Entities.PlayerRoles;

import chaos.rpg.Entities.BaseEntityClasses.Player;

public final class Warrior extends Player {
    public Warrior(
        String name,
        int maxHealth,
        int attack,
        int coins
    ) {
        super(name, maxHealth, attack, coins);
    }

    // Scale Stats
    @Override
    public void scale() {
        maxHealth = (int)(100 * (1 + ((level - 1) * .1)));
        attack = (int)(5 * (1 + ((level - 1) * .1)));
        health = maxHealth;
    }
}
