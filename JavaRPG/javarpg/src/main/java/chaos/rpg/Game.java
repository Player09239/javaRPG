package chaos.rpg;

import java.util.Scanner;

import chaos.rpg.UI.*;
import chaos.rpg.Utilities.*;

public class Game {
    public static void start() {
        Terminal.clear();
        Scanner input = new Scanner(System.in);

        IO.println("|=========================================================================================================================================|");
        IO.println("|               " + Weight.bold("MAIN MENU") + "                                                                                                                 |");
        IO.println("|=========================================================================================================================================|");

        IO.println(" ");

        IO.println("""
       _                    _____  _____   _____ 
      | |                  |  __ \\|  __ \\ / ____|
      | | __ ___   ____ _  | |__) | |__) | |  __ 
  _   | |/ _` \\ \\ / / _` | |  _  /|  ___/| | |_ |
 | |__| | (_| |\\ V / (_| | | | \\ \\| |    | |__| |
  \\____/ \\__,_| \\_/ \\__,_| |_|  \\_\\_|     \\_____|                   
        """);
        IO.println("A nightmare of a game made completely from Java.");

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
        IO.println("|               " + Weight.bold("[1] Start") + "                                                                                                                 |");
        IO.println("|=========================================================================================================================================|");

        int choice = input.nextInt();

        switch (choice) {
            case 1 -> {
                new Loading().menu(input);
                break;
            }
            default -> {
                start();
            }
        }

        input.close();
    }
}
