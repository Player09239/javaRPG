package chaos.rpg.Entities.BaseEntityClasses;

import dev.mccue.json.Json;
import dev.mccue.json.JsonDecoder;

public class Player {
    protected static String name;
    protected static int maxHealth;
    protected static int attack;
    protected static int coins;
    protected static int health;
    protected static int level = 1;
    protected static int xp = 0;
    protected static String role;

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
    public static int getCoins() {return coins;}
    public static int getHealth() {return health;} 
    public static int getMaxHealth() {return maxHealth;}
    public static int getAttack() {return attack;}
    public static String getName() {return name;}
    public static int getLevel() {return level;}
    public static int getXp() {return xp;}
    public static String getRole() {return role;}

    // Setters
    public static void setCoins(int newCoins) {coins = newCoins;}
    public static void setHealth(int newHealth) {health = newHealth;}
    public static void setMaxHealth(int newMaxHealth) {maxHealth = newMaxHealth;}
    public static void setAttack(int newAttack) {attack = newAttack;}
    public static void setName(String newName) {name = newName;}
    public static void setLevel(int newLevel) {level = newLevel;}
    public static void setXp(int newXp) {xp = newXp;}
    public static void setRole(String newRole) {role = newRole;}

    // Modifiers
    public static void modifyCoins(int amt) {coins += amt;}
    public static void modifyHealth(int amt) {health += amt;}
    public static void modifyMaxHealth(int amt) {maxHealth += amt;}
    public static void modifyAttack(int amt) {attack += amt;}
    public static void modifyLevel(int amt) {level += amt;}
    public static void modifyXp(int amt) {xp += amt;}

    // Load Data
    public static void loadPlayer(Json json) {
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
}