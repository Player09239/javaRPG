package chaos.rpg.UI;

import java.util.Scanner;

import chaos.rpg.Entities.BaseEntityClasses.Enemy;
import chaos.rpg.Entities.BaseEntityClasses.Player;
import chaos.rpg.Entities.EnemyClasses.Entity;
import chaos.rpg.Items.Items.Screw;
import chaos.rpg.Utilities.Bar;
import chaos.rpg.Utilities.Terminal;
import chaos.rpg.Utilities.Weight;

public class Battle {
    public void menu(Scanner input, Player plr) {
        Terminal.clear();

        IO.println("|=========================================================================================================================================|");
        IO.println("|               " + Weight.bold("MOB SELECTION") + "                                                                                                             |");
        IO.println("|=========================================================================================================================================|");

        IO.println(" ");

        IO.println("   " + Weight.bold("Node I"));
        IO.println("      " + Weight.bold("(1) Rusty Robot"));
        IO.println("         Health : 60k HP     Attack : 1 ATK");

        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");

        IO.println("|=========================================================================================================================================|");
        IO.println("|               " + Weight.bold("(0) Menu") + "                                                                                                                  |");
        IO.println("|=========================================================================================================================================|");

        int choice = input.nextInt();
        Enemy enemy;

        switch (choice) {
            case 0 -> {
                new Menu().menu(plr, input);
            }
            case 1 -> {
                enemy = new Entity(0);
                levelSelector(input, plr, enemy);
            }
            default -> {
                menu(input, plr);
            }
        }
    }

    private void levelSelector(Scanner input, Player plr, Enemy enemy) {
        Terminal.clear();

        IO.println("|=========================================================================================================================================|");
        IO.println("|               " + Weight.bold("LEVEL") + "                                                                                                                     |");
        IO.println("|=========================================================================================================================================|");

        IO.println(" ");
        IO.println("   Please enter a level for " + Weight.bold(enemy.getName()) + ". Mininum level is 1.");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");

        IO.println("|=========================================================================================================================================|");
        IO.println("|                                                                                                                                         |");
        IO.println("|=========================================================================================================================================|");

        int lv = input.nextInt();

        if (lv < 1) {
            levelSelector(input, plr, enemy);
        } else if (lv >= 1) {
            enemy.setLevel(lv);
            enemy.scale();
            battle(input, plr, enemy);
        }
    }

    private void battle(Scanner input, Player plr, Enemy enemy) {
        Terminal.clear();

        IO.println("|=========================================================================================================================================|");
        IO.println("|               " + Weight.bold("BATTLE") + "                                                                                                                     |");
        IO.println("|=========================================================================================================================================|");

        IO.println(" ");

        IO.println("   You have started a fight with a " + Weight.bold("Level " + enemy.getLevel() + " " + enemy.getName()));

        IO.println(" ");

        IO.println("   " + Weight.bold("Level 1 " + plr.getName() + " (YOU)"));
        IO.println("     " + Bar.coloredBar(plr.getHealth(), plr.getMaxHealth()));
        IO.println("         " + plr.getHealth() + " / " + plr.getMaxHealth());

        IO.println(" ");
        IO.println(" ");

        IO.println("   " + Weight.bold("Level " + enemy.getLevel() + " " + enemy.getName()));
        IO.println("     " + Bar.coloredBar(enemy.getHealth(), enemy.getMaxHealth()));
        IO.println("         " + enemy.getHealth() + " / " + enemy.getMaxHealth());

        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");
        IO.println(" ");

        IO.println("|=========================================================================================================================================|");
        IO.println("|               " + Weight.bold("(1) Attack        (2) Flee") + "                                                                                                |");
        IO.println("|=========================================================================================================================================|");

        int choice = input.nextInt();

        switch (choice) {
            case 1 -> {
                attack(input, plr, enemy);
            }
            case 2 -> {
                new Menu().menu(plr, input);
            }
            default -> {
                battle(input, plr, enemy);
            }
        }
    }

    private void attack(Scanner input, Player plr, Enemy enemy) {
        Terminal.clear();

        int enemyDamage = enemy.getAttack();
        int plrDamage = plr.getAttack();

        String enemyAction = Weight.bold(enemy.getName()) + " attacked " + Weight.bold(plr.getName()) + " and dealt " + Weight.bold(enemyDamage + " DMG");
        String plrAction = Weight.bold(plr.getName()) + " attacked " + Weight.bold(enemy.getName()) + " and dealt " + Weight.bold(plrDamage + " DMG");

        enemy.modifyHealth(-1 * plrDamage);
        enemy.executeTurn();

        plr.modifyHealth(-1 * enemyDamage);
        plr.executeTurn();

        if (plr.getHealth() > 0 && enemy.getHealth() > 0) {
            IO.println("|=========================================================================================================================================|");
            IO.println("|               " + Weight.bold("BATTLE") + "                                                                                                                     |");
            IO.println("|=========================================================================================================================================|");

            IO.println(" ");
            IO.println(" ");
            IO.println(" ");

            IO.println("   " + Weight.bold("Level 1 " + plr.getName() + " (YOU)"));
            IO.println("     " + Bar.coloredBar(plr.getHealth(), plr.getMaxHealth()));
            IO.println("         " + plr.getHealth() + " / " + plr.getMaxHealth());

            IO.println(" ");
            IO.println(" ");

            IO.println("   " + Weight.bold("Level " + enemy.getLevel() + " " + enemy.getName()));
            IO.println("     " + Bar.coloredBar(enemy.getHealth(), enemy.getMaxHealth()));
            IO.println("         " + enemy.getHealth() + " / " + enemy.getMaxHealth());

            IO.println(" ");
            IO.println(" ");

            IO.println("   Log");
            IO.println("      " + plrAction);
            IO.println("      " + enemyAction);
            IO.println(" ");
            IO.println(" ");
            IO.println(" ");
            IO.println(" ");
            IO.println(" ");
            IO.println(" ");
            IO.println(" ");
            IO.println(" ");
            IO.println(" ");
            IO.println(" ");
            IO.println(" ");
            IO.println(" ");

            IO.println("|=========================================================================================================================================|");
            IO.println("|               " + Weight.bold("(1) Attack        (2) Flee") + "                                                                                                |");
            IO.println("|=========================================================================================================================================|");

            int choice = input.nextInt();

            switch (choice) {
                case 1 -> {
                    attack(input, plr, enemy);
                }
                case 2 -> {
                    new Menu().menu(plr, input);
                }
                default -> {
                    attack(input, plr, enemy);
                }
            }
        } else if (enemy.getHealth() <= 0) {
            enemy.setHealth(0);

            plr.addItemToInventory(new Screw(1));

            IO.println("|=========================================================================================================================================|");
            IO.println("|               " + Weight.bold("BATTLE") + "                                                                                                                     |");
            IO.println("|=========================================================================================================================================|");

            IO.println("""
       __      ___      _                   
       \\ \\    / (_)    | |                  
        \\ \\  / / _  ___| |_ ___  _ __ _   _ 
         \\ \\/ / | |/ __| __/ _ \\| '__| | | |
          \\  /  | | (__| || (_) | |  | |_| |
           \\/   |_|\\___|\\__\\___/|_|   \\__, |
                                       __/ |
                                      |___/ 
            """);

            IO.println("   " + Weight.bold("Level 1 " + plr.getName() + " (YOU)"));
            IO.println("     " + Bar.coloredBar(plr.getHealth(), plr.getMaxHealth()));
            IO.println("         " + plr.getHealth() + " / " + plr.getMaxHealth());

            IO.println(" ");
            IO.println(" ");

            IO.println("   " + Weight.bold("Level " + enemy.getLevel() + " " + enemy.getName()));
            IO.println("     " + Bar.coloredBar(enemy.getHealth(), enemy.getMaxHealth()));
            IO.println("         " + enemy.getHealth() + " / " + enemy.getMaxHealth());

            IO.println(" ");
            IO.println(" ");

            IO.println("   Log");
            IO.println("      " + plrAction);
            IO.println("      " + enemy.getName() + " dies");

            IO.println(" ");
            IO.println(" ");
            IO.println(" ");
            IO.println(" ");
            IO.println(" ");
            IO.println(" ");

            IO.println("|=========================================================================================================================================|");
            IO.println("|               " + Weight.bold("(1) Menu") + "                                                                                                                  |");
            IO.println("|=========================================================================================================================================|");

            int choice = input.nextInt();

            switch (choice) {
                case 1 -> {
                    new Menu().menu(plr, input);
                }
                default -> {
                    new Menu().menu(plr, input);
                }
            }
        } else if (plr.getHealth() <= 0) {
            plr.setHealth(0);

            IO.println("|=========================================================================================================================================|");
            IO.println("|               " + Weight.bold("BATTLE") + "                                                                                                                     |");
            IO.println("|=========================================================================================================================================|");

            IO.println("""
        _____        __           _   
       |  __ \\      / _|         | |  
       | |  | | ___| |_ ___  __ _| |_ 
       | |  | |/ _ \\  _/ _ \\/ _` | __|
       | |__| |  __/ ||  __/ (_| | |_ 
       |_____/ \\___|_| \\___|\\__,_|\\__|
                                
                                
            """);

            IO.println("   " + Weight.bold("Level 1 " + plr.getName() + " (YOU)"));
            IO.println("     " + Bar.coloredBar(plr.getHealth(), plr.getMaxHealth()));
            IO.println("         " + plr.getHealth() + " / " + plr.getMaxHealth());

            IO.println(" ");
            IO.println(" ");

            IO.println("   " + Weight.bold("Level " + enemy.getLevel() + " " + enemy.getName()));
            IO.println("     " + Bar.coloredBar(enemy.getHealth(), enemy.getMaxHealth()));
            IO.println("         " + enemy.getHealth() + " / " + enemy.getMaxHealth());

            IO.println(" ");
            IO.println(" ");

            IO.println("   Log");
            IO.println("      " + plrAction);
            IO.println("      " + enemyAction);
            IO.println("      " + plr.getName() + " dies");

            IO.println(" ");
            IO.println(" ");
            IO.println(" ");
            IO.println(" ");
            IO.println(" ");

            IO.println("|=========================================================================================================================================|");
            IO.println("|               " + Weight.bold("(1) Menu") + "                                                                                                                  |");
            IO.println("|=========================================================================================================================================|");

            int choice = input.nextInt();

            switch (choice) {
                case 1 -> {
                    new Menu().menu(plr, input);
                }
                default -> {
                    new Menu().menu(plr, input);
                }
            }
        }
    }
}
