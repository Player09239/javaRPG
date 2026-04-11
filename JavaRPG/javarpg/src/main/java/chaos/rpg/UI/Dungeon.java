package chaos.rpg.UI;

import java.util.Scanner;

import chaos.rpg.Entities.BaseEntityClasses.Player;
import chaos.rpg.Utilities.Terminal;
import chaos.rpg.Utilities.Weight;

public class Dungeon {
    public void menu(Scanner input, Player plr) {
        Terminal.clear();

        IO.println("|=========================================================================================================================================|");
        IO.println("|               " + Weight.bold("DUNGEON") + "                                                                                                                   |");
        IO.println("|=========================================================================================================================================|");

        IO.println(" ");

        IO.println("   " + Weight.bold("Node I-1"));

        IO.println(" ");

        IO.println("      " + Weight.bold("Enemies"));
        IO.println("         x1 Rusty Robot");
        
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
        IO.println("|               " + Weight.bold("(1) Menu        (2) Start Dungeon") + "                                                                                         |");
        IO.println("|=========================================================================================================================================|");
    }
}
