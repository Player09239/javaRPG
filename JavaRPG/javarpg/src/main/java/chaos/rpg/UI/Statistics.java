package chaos.rpg.UI;

import java.util.Scanner;

import chaos.rpg.Entities.BaseEntityClasses.Player;
import chaos.rpg.Utilities.Bar;
import chaos.rpg.Utilities.Terminal;
import chaos.rpg.Utilities.Weight;

public class Statistics {
    public static void menu(Scanner input, Player plr) {
        Terminal.clear();

        IO.println("|=========================================================================================================================================|");
        IO.println("|               " + Weight.bold("STATISTICS") + "                                                                                                                |");
        IO.println("|=========================================================================================================================================|");

        IO.println(" ");
        
        IO.println("   " + Weight.bold("Name : ") + plr.getName());

        IO.println(" ");

        IO.println("   " + Weight.bold("Level : ") + plr.getLevel() + "                                  " + Weight.bold("XP : ") + plr.getXp());
        IO.println("   " + Bar.barify(plr.getXp(), 120));

        IO.println(" ");

        IO.println("   " + "> " + Weight.bold("Role : " + plr.getRole()));
        IO.println("   " + Weight.bold("Health : ") + plr.getMaxHealth() + " HP");
        IO.println("   " + Weight.bold("Attack : ") + plr.getAttack() + " ATK");

        IO.println(" ");

        IO.println("   " + Weight.bold("Coins : ") + plr.getCoins());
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
        IO.println("|               " + Weight.bold("(1) Menu") + "                                                                                                                  |");
        IO.println("|=========================================================================================================================================|");

        int choice = input.nextInt();

        switch (choice) {
            case 1 -> {
                new Menu().menu(plr, input);
            }
            default -> {
                menu(input, plr);
            }
        }

    }
}
