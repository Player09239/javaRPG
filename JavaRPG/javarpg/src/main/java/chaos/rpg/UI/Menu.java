package chaos.rpg.UI;

import java.util.Scanner;

import chaos.rpg.Entities.BaseEntityClasses.Player;
import chaos.rpg.Utilities.Color;
import chaos.rpg.Utilities.Data;
import chaos.rpg.Utilities.Terminal;
import chaos.rpg.Utilities.Weight;
import chaos.rpg.UI.*;

public class Menu {
    public static void menu(Player plr, Scanner input) {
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

        int choice = input.nextInt();

        switch (choice) {
            case 0 -> {
                Data.save(plr);
            }
            case 1 -> {
                new Statistics().menu(input, plr);
            }
            default -> {
                menu(plr, input);
            }
        }

        input.close();
    }
}
