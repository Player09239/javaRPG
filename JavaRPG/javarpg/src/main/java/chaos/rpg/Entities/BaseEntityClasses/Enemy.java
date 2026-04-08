package chaos.rpg.Entities.BaseEntityClasses;

public class Enemy {
    protected static String name;
    protected static int maxHealth;
    protected static int health;
    protected static int attack;

    public Enemy(
        String name,
        int maxHealth,
        int attack
    ) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.attack = attack;
    }

    // Getters
    public static String getName() {return name;}
    public static int getMaxHealth() {return maxHealth;}
    public static int getHealth() {return health;}
    public static int getAttack() {return attack;}

    // Setters
    public static void setName(String newName) {name = newName;}
    public static void setMaxHealth(int newMaxHealth) {maxHealth = newMaxHealth;}
    public static void setHealth(int newHealth) {health = newHealth;}
    public static void setAttack(int newAttack) {attack = newAttack;}

    // Modifiers
    public static void modifyMaxHealth(int amt) {maxHealth += amt;}
    public static void modifyHealth(int amt) {maxHealth += amt;}
    public static void modifyAttack(int amt) {attack += amt;}
}
