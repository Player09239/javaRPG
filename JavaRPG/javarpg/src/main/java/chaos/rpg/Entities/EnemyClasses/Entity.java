package chaos.rpg.Entities.EnemyClasses;

import chaos.rpg.Entities.BaseEntityClasses.Enemy;

public class Entity extends Enemy {
    public Entity(int level) {
        super("Entity", 60000, 1, level);
    }
}
