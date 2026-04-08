package chaos.rpg.UI;

import java.util.Scanner;

import chaos.rpg.Entities.BaseEntityClasses.Player;
import chaos.rpg.Entities.PlayerRoles.Assassin;
import chaos.rpg.Entities.PlayerRoles.Tank;
import chaos.rpg.Entities.PlayerRoles.Warrior;
import chaos.rpg.Utilities.Terminal;
import chaos.rpg.Utilities.Weight;

public class Role {
    public void menu(Player plr, Scanner input) {
        Terminal.clear();

        IO.println("|=========================================================================================================================================|");
        IO.println("|               " + Weight.bold("ROLE") + "                                                                                                                      |");
        IO.println("|=========================================================================================================================================|");

        IO.println(" ");

        IO.println("   Choose a role for your character");

        IO.println(" ");

        IO.println("   " + Weight.bold("(1) Warrior"));
        IO.println("      Base Health : 100 HP");
        IO.println("      Base Attack : 5 ATK");

        IO.println(" ");

        IO.println("   " + Weight.bold("(2) Tank"));
        IO.println("      Base Health : 125 HP");
        IO.println("      Base Attack : 4 ATK");

        IO.println(" ");

        IO.println("   " + Weight.bold("(3) Assassin"));
        IO.println("      Base Health : 75 HP");
        IO.println("      Base Attack : 6 ATK");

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

        Player newPlr;

        switch (choice) {
            case 1 -> {
                newPlr = new Warrior(
                    plr.getName(),
                    plr.getHealth(),
                    plr.getAttack(),
                    plr.getCoins()
                );
                newPlr.setRole("Warrior");

                newPlr.scale();
                new Menu().menu(newPlr, input);
            }
            case 2 -> {
                newPlr = new Tank(
                    plr.getName(),
                    plr.getHealth(),
                    plr.getAttack(),
                    plr.getCoins()
                );
                newPlr.setRole("Tank");

                newPlr.scale();
                new Menu().menu(newPlr, input);
            }
            case 3 -> {
                newPlr = new Assassin(
                    plr.getName(),
                    plr.getHealth(),
                    plr.getAttack(),
                    plr.getCoins()
                );
                newPlr.setRole("Assassin");

                newPlr.scale();
                new Menu().menu(newPlr, input);
            }
            default -> {
                menu(plr, input);
            }
        }

        input.close();
    }
}
