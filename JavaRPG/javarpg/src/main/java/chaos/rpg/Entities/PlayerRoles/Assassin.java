package chaos.rpg.Entities.PlayerRoles;

import chaos.rpg.Entities.BaseEntityClasses.Player;

public final class Assassin extends Player {
    public Assassin(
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
        maxHealth = (int)(75 * (1 + ((level - 1) * .1)));
        attack = (int)(6 * (1 + ((level - 1) * .1)));
        health = maxHealth;
    }
}
