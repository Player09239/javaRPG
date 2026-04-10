package chaos.rpg.UI;

import java.util.List;
import java.util.Scanner;

import chaos.rpg.Entities.BaseEntityClasses.Enemy;
import chaos.rpg.Entities.BaseEntityClasses.Player;
import chaos.rpg.Entities.EnemyClasses.RustyRobot;
import chaos.rpg.Items.BaseItemClasses.Item;
import chaos.rpg.Utilities.Bar;
import chaos.rpg.Utilities.Color;
import chaos.rpg.Utilities.Terminal;
import chaos.rpg.Utilities.Weight;

public class Battle {
    public void menu(Scanner input, Player plr) {
        Terminal.clear();
        plr.scale();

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
                enemy = new RustyRobot(0);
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

            List<Item> loot = enemy.getDrops();
            int items = 0;
            int coinsDrop = enemy.getCoinsDrop();
            int xpDrop = enemy.getXpDrop();

            IO.println("|=========================================================================================================================================|");
            IO.println("|               " + Weight.bold("BATTLE") + "                                                                                                                     |");
            IO.println("|=========================================================================================================================================|");

            IO.println("   " + Color.whitebg("VICTORY"));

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
            IO.println("      " + enemy.getName() + " dies");

            IO.println(" ");
            IO.println("   " + Weight.bold("Rewards"));
            IO.println("      " + Weight.bold("Common") + "Coin - x" + coinsDrop);
            plr.modifyCoins(coinsDrop);
            IO.println("      " + Weight.bold("Common") + "XP - x" + xpDrop);
            plr.modifyXp(xpDrop);
            for (Item v : loot) {
                plr.addItemToInventory(v);
                IO.println("      " + Weight.bold(v.getRarity()) + " " + v.getName() + " - x" + v.getAmount());
                items++;
            }

            for (int i = 0; i < 7 - items; i++) {
                IO.println(" ");
            }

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

            IO.println("   " + Color.whitebg("DEFEAT"));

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
            IO.println("      " + plr.getName() + " dies");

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
