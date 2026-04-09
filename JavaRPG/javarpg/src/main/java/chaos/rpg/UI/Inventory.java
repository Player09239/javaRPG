package chaos.rpg.UI;

import java.util.Scanner;

import chaos.rpg.Entities.BaseEntityClasses.Player;
import chaos.rpg.Items.BaseItemClasses.Item;
import chaos.rpg.Utilities.Bar;
import chaos.rpg.Utilities.Terminal;
import chaos.rpg.Utilities.Weight;

public class Inventory {
    public void menu(Scanner input, Player plr) {
        Terminal.clear();

        IO.println("|=========================================================================================================================================|");
        IO.println("|               " + Weight.bold("INVENTORY") + "                                                                                                                 |");
        IO.println("|=========================================================================================================================================|");
        IO.println(" ");

        IO.println("   " + Weight.bold("Inventory"));

        for (Item v : plr.getInventory()) {
            IO.println("      " + Weight.bold(v.getRarity()) + " " + v.getName() + " - x" + v.getAmount());
        }
        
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
