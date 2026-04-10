package chaos.rpg.Entities.EnemyClasses;

import java.util.ArrayList;
import java.util.List;

import chaos.rpg.Entities.BaseEntityClasses.Enemy;
import chaos.rpg.Items.BaseItemClasses.Item;
import chaos.rpg.Items.Items.Screw;

public class RustyRobot extends Enemy {
    public RustyRobot(int level) {
        super("Rusty Robot", 93, 4, level);
    }

    @Override
    public List<Item> getDrops() {
        int screwAmount = (int)(Math.random() * 7);

        List<Item> loot = new ArrayList<>();

        if (screwAmount > 0) loot.add(new Screw(screwAmount));

        return loot;
    }

    @Override
    public int getXpDrop() {
        return (int)(25 * (1 + (level * 1.2)));
    }

    @Override
    public int getCoinsDrop() {
        return (int)(7 * (1 + (level * 1.2)));
    }
}
