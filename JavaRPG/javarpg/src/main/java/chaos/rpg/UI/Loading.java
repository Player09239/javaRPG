package chaos.rpg.UI;

import java.util.Scanner;

import chaos.rpg.Entities.BaseEntityClasses.Player;
import chaos.rpg.Utilities.Color;
import chaos.rpg.Utilities.Data;
import chaos.rpg.Utilities.Terminal;
import chaos.rpg.Utilities.Weight;

public class Loading {
    public static void menu(Scanner input) {
        Terminal.clear();

        Player plr = new Player("", 100, 5, 0);

        IO.println("|=========================================================================================================================================|");
        IO.println("|               " + Weight.bold("DATA") + "                                                                                                                      |");
        IO.println("|=========================================================================================================================================|");

        IO.println(" ");
        IO.println("   Would you like to load your data from " + Weight.bold("userData.json") + " or make a new character?");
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
        IO.println("|               " + Weight.bold("(1) Load Data        (2) Make new character") + "                                                                               |");
        IO.println("|=========================================================================================================================================|");

        int choice = input.nextInt();

        switch (choice) {
            case 1 -> {
                Data.load(input, plr);
                break;
            }
            case 2 -> {
                IO.print("> Type character name: ");
                Scanner nameInput = new Scanner(System.in);
                String name = nameInput.nextLine();

                plr.setName(name);

                new Role().menu(plr, nameInput);
                break;
            }
            default -> {
                menu(input);
            }
        }

        input.close();
    }
}
