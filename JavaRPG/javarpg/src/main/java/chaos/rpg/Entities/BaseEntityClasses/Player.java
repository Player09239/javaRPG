package chaos.rpg.Entities.BaseEntityClasses;

import dev.mccue.json.Json;
import dev.mccue.json.JsonDecoder;

public class Player {
    protected String name;
    protected int maxHealth;
    protected int attack;
    protected int coins;
    protected int health;
    protected int level = 1;
    protected int xp = 0;
    protected String role;

    public Player(
        String name,
        int maxHealth,
        int attack,
        int coins
    ) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.attack = attack;
        this.coins = coins;
        this.health = maxHealth;
    }


    // Getters
    public int getCoins() {return coins;}
    public int getHealth() {return health;} 
    public int getMaxHealth() {return maxHealth;}
    public int getAttack() {return attack;}
    public String getName() {return name;}
    public int getLevel() {return level;}
    public int getXp() {return xp;}
    public String getRole() {return role;}

    // Setters
    public void setCoins(int newCoins) {coins = newCoins;}
    public void setHealth(int newHealth) {health = newHealth;}
    public void setMaxHealth(int newMaxHealth) {maxHealth = newMaxHealth;}
    public void setAttack(int newAttack) {attack = newAttack;}
    public void setName(String newName) {name = newName;}
    public void setLevel(int newLevel) {level = newLevel;}
    public void setXp(int newXp) {xp = newXp;}
    public void setRole(String newRole) {role = newRole;}

    // Modifiers
    public void modifyCoins(int amt) {coins += amt;}
    public void modifyHealth(int amt) {health += amt;}
    public void modifyMaxHealth(int amt) {maxHealth += amt;}
    public void modifyAttack(int amt) {attack += amt;}
    public void modifyLevel(int amt) {level += amt;}
    public void modifyXp(int amt) {xp += amt;}

    // Load Data
    public void loadPlayer(Json json) {
        coins = JsonDecoder.field(json, "coins", JsonDecoder.int_());
        health = JsonDecoder.field(json, "health", JsonDecoder.int_());
        maxHealth = JsonDecoder.field(json, "maxHealth", JsonDecoder.int_());
        attack = JsonDecoder.field(json, "attack", JsonDecoder.int_());
        level = JsonDecoder.field(json, "level", JsonDecoder.int_());
        xp = JsonDecoder.field(json, "xp", JsonDecoder.int_());
        name = JsonDecoder.field(json, "name", JsonDecoder.string());
        role = JsonDecoder.field(json, "role", JsonDecoder.string());
    }

    // Scale Stats
    public void scale() {}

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
}