package chaos.rpg.Entities.BaseEntityClasses;

import java.util.ArrayList;
import java.util.List;

import chaos.rpg.Items.BaseItemClasses.Item;

public class Enemy {
    protected String name;
    protected int maxHealth;
    protected int health;
    protected int attack;
    protected int level;

    public Enemy(
        String name,
        int maxHealth,
        int attack,
        int level
    ) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.attack = attack;
        this.level = level;
    }

    // Getters
    public String getName() {return name;}
    public int getMaxHealth() {return maxHealth;}
    public int getHealth() {return health;}
    public int getAttack() {return attack;}
    public int getLevel() {return level;}

    // Setters
    public void setName(String newName) {name = newName;}
    public void setMaxHealth(int newMaxHealth) {maxHealth = newMaxHealth;}
    public void setHealth(int newHealth) {health = newHealth;}
    public void setAttack(int newAttack) {attack = newAttack;}
    public void setLevel(int newLevel) {level = newLevel;}

    // Modifiers
    public void modifyMaxHealth(int amt) {maxHealth += amt;}
    public void modifyHealth(int amt) {health += amt;}
    public void modifyAttack(int amt) {attack += amt;}
    public void modifyLevel(int amt) {level += amt;}

    // Scale Stats
    public void scale() {
        maxHealth = (int)(maxHealth * (1 + ((level - 1) * .1)));
        attack = (int)(attack * (1 + ((level - 1) * .1)));
        health = maxHealth;
    }

    // Status Effects
    protected boolean isPoisoned = false;

    public void executeTurn() {
        if (isPoisoned) {
            this.modifyHealth((int)(this.getMaxHealth() / .01));
        }
    }

    // Getters for SE
    public boolean getIsPoisoned() {return isPoisoned;}

    // Setters for SE
    public boolean setIsPoisoned() {return isPoisoned;}

    // Override later
    public List<Item> getDrops() {return new ArrayList<>();}
    public int getXpDrop() {return 0;}
    public int getCoinsDrop() {return 0;}
}
