package chaos.rpg.UI;

import java.util.Scanner;

import chaos.rpg.Entities.BaseEntityClasses.Enemy;
import chaos.rpg.Entities.BaseEntityClasses.Player;
import chaos.rpg.Entities.EnemyClasses.Entity;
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
        IO.println("|               " + Weight.bold("LEVEL") + "                                                                                                     |");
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
            battle(input, plr, enemy);
        }
    }

    private void battle(Scanner input, Player plr, Enemy enemy) {
        Terminal.clear();

        IO.println("|=========================================================================================================================================|");
        IO.println("|               " + Weight.bold("BATTLE") + "                                                                                                    |");
        IO.println("|=========================================================================================================================================|");

        IO.println(" ");

        IO.println("   You have started a fight with a " + Weight.bold("Level " + enemy.getLevel() + " " + enemy.getName()));

        IO.println(" ");

        IO.println("   " + Weight.bold("Level 1 " + plr.getName() + " (YOU)") + "                            " + plr.getHealth() + " / " + plr.getMaxHealth());
        IO.println("   " + Bar.coloredBar(plr.getHealth(), plr.getMaxHealth()));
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
        IO.println("|               " + Weight.bold("(1) Attack        (2) Flee") + "                                                                                                |");
        IO.println("|=========================================================================================================================================|");

        int choice = input.nextInt();

        switch (choice) {
            default -> {
                battle(input, plr, enemy);
            }
        }
    }
}
