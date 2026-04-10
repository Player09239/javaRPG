package chaos.rpg.Utilities;

import chaos.rpg.Items.BaseItemClasses.Item;
import chaos.rpg.Items.Items.Screw;
import chaos.rpg.Items.Items.Thing;

public class ItemCreate {
    public static Item create(String name, int amt) {
        switch (name) {
            case "Screw" -> {
                IO.println("Created Screw > " + amt);
                return new Screw(amt);
            }
            case "Thing" -> {
                IO.println("Created Thing > " + amt);
                return new Thing(amt);
            }
            default -> {
                return new Item(name, amt, "UNKNOWN");
            }
        }
    }
}
