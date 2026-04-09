package chaos.rpg.UI;

import java.util.Scanner;

import chaos.rpg.Entities.BaseEntityClasses.Player;
import chaos.rpg.Utilities.Data;
import chaos.rpg.Utilities.Terminal;
import chaos.rpg.Utilities.Weight;

public class Menu {
    public void menu(Player plr, Scanner input) {
        Terminal.clear();

        IO.println("|=========================================================================================================================================|");
        IO.println("|               " + Weight.bold("MENU") + "                                                                                                                      |");
        IO.println("|=========================================================================================================================================|");

        IO.println(" ");

        IO.println("   " + Weight.bold("(0) Save & Exit"));
        IO.println("      Saves your game in the userData.json file and terminates the program.");

        IO.println(" ");

        IO.println("   " + Weight.bold("(1) Statistics"));
        IO.println("      View your character's statistics");

        IO.println(" ");

        IO.println("   " + Weight.bold("(2) Battle"));
        IO.println("      Fight unknown entities cross different nodes");

        IO.println(" ");

        IO.println("   " + Weight.bold("(3) Inventory"));
        IO.println("      Take a look at what you got");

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

        int choice = input.nextInt();

        switch (choice) {
            case 0 -> {
                Data.save(plr);
            }
            case 1 -> {
                new Statistics().menu(input, plr);
            }
            case 2 -> {
                new Battle().menu(input, plr);
            }
            case 3 -> {
                new Inventory().menu(input, plr);
            }
            default -> {
                menu(plr, input);
            }
        }

        input.close();
    }
}
