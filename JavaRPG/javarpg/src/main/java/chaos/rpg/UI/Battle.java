package chaos.rpg.UI;

import java.util.List;
import java.util.Scanner;

import chaos.rpg.Entities.BaseEntityClasses.Enemy;
import chaos.rpg.Entities.BaseEntityClasses.Player;
import chaos.rpg.Items.BaseItemClasses.Item;
import chaos.rpg.Utilities.Bar;
import chaos.rpg.Utilities.Color;
import chaos.rpg.Utilities.ItemListCombine;
import chaos.rpg.Utilities.Terminal;
import chaos.rpg.Utilities.Weight;

public class Battle {
    public void battle1(Scanner input, Player plr, Enemy enemy) {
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
                attack1(input, plr, enemy);
            }
            case 2 -> {
                new Menu().menu(plr, input);
            }
            default -> {
                battle1(input, plr, enemy);
            }
        }
    }

    private void attack1(Scanner input, Player plr, Enemy enemy) {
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
                    attack1(input, plr, enemy);
                }
                case 2 -> {
                    new Menu().menu(plr, input);
                }
                default -> {
                    attack1(input, plr, enemy);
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

    // 2 enemies case
    public void battle2(Scanner input, Player plr, Enemy enemy, Enemy enemy2) {
        Terminal.clear();

        IO.println("|=========================================================================================================================================|");
        IO.println("|               " + Weight.bold("BATTLE") + "                                                                                                                     |");
        IO.println("|=========================================================================================================================================|");

        IO.println(" ");

        IO.println("   You have started a fight with a " + Weight.bold("Level " + enemy2.getLevel() + " " + enemy2.getName()) + " and " + Weight.bold("Level " + enemy2.getLevel() + " " + enemy2.getName()));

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

        IO.println("   " + Weight.bold("Level " + enemy2.getLevel() + " " + enemy2.getName()));
        IO.println("     " + Bar.coloredBar(enemy2.getHealth(), enemy2.getMaxHealth()));
        IO.println("         " + enemy2.getHealth() + " / " + enemy2.getMaxHealth());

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
        IO.println("|               " + Weight.bold("(1) Attack First       (1) Attack Second       (3) Flee") + "                                                                  |");
        IO.println("|=========================================================================================================================================|");

        int choice = input.nextInt();

        switch (choice) {
            case 1 -> {
                attack2(input, plr, enemy, enemy2, 1);
            }
            case 2 -> {
                attack2(input, plr, enemy, enemy2, 2);
            }
            case 3 -> {
                new Menu().menu(plr, input);
            }
            default -> {
                battle2(input, plr, enemy, enemy2);
            }
        }
    }

    private void attack2(Scanner input, Player plr, Enemy enemy, Enemy enemy2, int whichEnemy) {
        Terminal.clear();

        int enemyDamage = enemy.getAttack();
        int enemy2Damage = enemy2.getAttack();
        int plrDamage = plr.getAttack();

        String enemyAction = Weight.bold(enemy.getName()) + " attacked " + Weight.bold(plr.getName()) + " and dealt " + Weight.bold(enemyDamage + " DMG");
        String enemy2Action = Weight.bold(enemy2.getName()) + " attacked " + Weight.bold(plr.getName()) + " and dealt " + Weight.bold(enemy2Damage + " DMG");
        String plrAction = Weight.bold(plr.getName()) + " attacked " + Weight.bold(enemy.getName()) + " and dealt " + Weight.bold(plrDamage + " DMG");

        if (whichEnemy == 1) {
            enemy.modifyHealth(-1 * plrDamage);
            enemy.executeTurn();
        } else if (whichEnemy == 2) {
            enemy2.modifyHealth(-1 * plrDamage);
            enemy2.executeTurn();
        }

        if (enemy.getHealth() > 0) plr.modifyHealth(-1 * enemyDamage);
        if (enemy2.getHealth() > 0) plr.modifyHealth(-1 * enemy2Damage);
        plr.executeTurn();

        if (enemy.getHealth() <= 0) enemy.setHealth(0);
        if (enemy2.getHealth() <= 0) enemy2.setHealth(0);

        if (plr.getHealth() > 0 && enemy.getHealth() > 0 && enemy2.getHealth() > 0) {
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

            IO.println("   " + Weight.bold("Level " + enemy2.getLevel() + " " + enemy2.getName()));
            IO.println("     " + Bar.coloredBar(enemy2.getHealth(), enemy2.getMaxHealth()));
            IO.println("         " + enemy2.getHealth() + " / " + enemy2.getMaxHealth());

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
            IO.println("|               " + Weight.bold("(1) Attack First       (1) Attack Second       (3) Flee") + "                                                                  |");
            IO.println("|=========================================================================================================================================|");

            int choice = input.nextInt();

            switch (choice) {
                case 1 -> {
                    attack2(input, plr, enemy, enemy2, 1);
                }
                case 2 -> {
                    attack2(input, plr, enemy, enemy2, 2);
                }
                case 3 -> {
                    new Menu().menu(plr, input);
                }
                default -> {
                    attack2(input, plr, enemy, enemy2, 1);
                }
            }
        } else if (enemy.getHealth() <= 0 && enemy2.getHealth() <= 0) {
            enemy.setHealth(0);
            enemy2.setHealth(0);

            List<Item> loot = ItemListCombine.combine2(enemy.getDrops(), enemy2.getDrops());            int items = 0;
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

            IO.println("   " + Weight.bold("Level " + enemy2.getLevel() + " " + enemy2.getName()));
            IO.println("     " + Bar.coloredBar(enemy2.getHealth(), enemy2.getMaxHealth()));
            IO.println("         " + enemy2.getHealth() + " / " + enemy2.getMaxHealth());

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

            for (int i = 0; i < 4 - items; i++) {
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

            IO.println("   " + Weight.bold("Level " + enemy2.getLevel() + " " + enemy2.getName()));
            IO.println("     " + Bar.coloredBar(enemy2.getHealth(), enemy2.getMaxHealth()));
            IO.println("         " + enemy2.getHealth() + " / " + enemy2.getMaxHealth());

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
