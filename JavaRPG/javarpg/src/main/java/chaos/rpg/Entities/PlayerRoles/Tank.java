package chaos.rpg.Entities.PlayerRoles;

import chaos.rpg.Entities.BaseEntityClasses.Player;

public final class Tank extends Player {
    public Tank(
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
        maxHealth = (int)(125 * (1 + ((level - 1) * .1)));
        attack = (int)(4 * (1 + ((level - 1) * .1)));
        health = maxHealth;
    }
}
