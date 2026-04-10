package chaos.rpg.Utilities;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import chaos.rpg.Entities.BaseEntityClasses.Player;
import chaos.rpg.Entities.PlayerRoles.Assassin;
import chaos.rpg.Entities.PlayerRoles.Tank;
import chaos.rpg.Entities.PlayerRoles.Warrior;
import chaos.rpg.Items.BaseItemClasses.Item;
import chaos.rpg.UI.Menu;
import dev.mccue.json.Json;
import dev.mccue.json.JsonEncodable;

public class Data {
    public static void save(Player plr) {
        @SuppressWarnings("static-access")
        List<Item> formattedInventory = new ArrayList<>();
        for (Item v : plr.getInventory()) {
            if (v != null) {
                formattedInventory.add(v);
            }
        }

        record dat(Player plr, List<Item> formattedInventory) implements JsonEncodable {
            @Override
            public Json toJson() {
                return Json.objectBuilder()
                    .put("name", plr.getName())
                    .put("maxHealth", plr.getMaxHealth())
                    .put("health", plr.getHealth())
                    .put("attack", plr.getAttack())
                    .put("coins", plr.getCoins())
                    .put("level", plr.getLevel())
                    .put("xp", plr.getXp())
                    .put("role", plr.getRole())
                    .put("inventory", formattedInventory)
                    .build();
            }
        }

        var data = new dat(plr, formattedInventory);

        try {
            Files.writeString(Path.of("userData.json"), Json.write(data));
        } catch (IOException e) {
            IO.println(e);
        }
    }

    public static void load(Scanner input, Player plr) {
        try {
            BufferedReader reader = Files.newBufferedReader(Path.of("userData.json"));
            Json out = Json.read(reader);
            plr.loadPlayer(out);
            
            Player newPlr = null;

            switch (plr.getRole()) {
                case "Warrior" -> {
                    newPlr = new Warrior(
                        plr.getName(),
                        plr.getHealth(),
                        plr.getAttack(),
                        plr.getCoins()
                    );
                    newPlr.setRole("Warrior");
                    newPlr.setInventory(plr.getInventory());

                    newPlr.scale();
                    new Menu().menu(newPlr, input);
                }
                case "Tank" -> {
                    newPlr = new Tank(
                        plr.getName(),
                        plr.getHealth(),
                        plr.getAttack(),
                        plr.getCoins()
                    );
                    newPlr.setRole("Tank");
                    newPlr.setInventory(plr.getInventory());

                    newPlr.scale();
                    new Menu().menu(newPlr, input);
                }
                case "Assassin" -> {
                    newPlr = new Assassin(
                        plr.getName(),
                        plr.getHealth(),
                        plr.getAttack(),
                        plr.getCoins()
                    );
                    newPlr.setRole("Assassin");
                    newPlr.setInventory(plr.getInventory());

                    newPlr.scale();
                    new Menu().menu(newPlr, input);
                }
            }

            new Menu().menu(plr, input);
        } catch (IOException e) {
            IO.println(e);
        }
    }
}
