package chaos.rpg.Items.BaseItemClasses;

import dev.mccue.json.Json;
import dev.mccue.json.JsonEncodable;

public class Item implements JsonEncodable {
    protected String name;
    protected int amount;
    protected String rarity;

    public Item(
        String name,
        int amount,
        String rarity
    ) {
        this.name = name;
        this.amount = amount;
        this.rarity = rarity;
    }

    // Getters
    public String getName() {return name;}
    public int getAmount() {return amount;}
    public String getRarity() {return rarity;}

    // Setters
    public void setAmount(int newAmount) {amount = newAmount;}

    // Modifiers
    public void modifyAmount(int amt) {amount += amt;}

    // Encode
    @Override
    public Json toJson() {
        return Json.objectBuilder()
            .put("itemName", name)
            .put("amount", amount)
            .put("rarity", rarity)
            .build();
    }
}
