package chaos.rpg.Utilities;

import chaos.rpg.Items.BaseItemClasses.Item;
import chaos.rpg.Items.Items.Screw;

public class ItemCreate {
    public static Item create(String name, int amt) {
        switch (name) {
            case "Screw" -> {
                return new Screw(amt);
            }
            default -> {
                return new Item(name, amt, "UNKNOWN");
            }
        }
    }
}
