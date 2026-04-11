package chaos.rpg.Utilities;

import java.util.ArrayList;
import java.util.List;

import chaos.rpg.Items.BaseItemClasses.Item;

public class ItemListCombine {
    public static List<Item> combine2(List<Item> list1, List<Item> list2) {
        List<Item> list = new ArrayList<>();

        for (Item v : list1) {
            if (list.contains(v)) {
                for (Item w : list) {
                    if (w == v) {
                        // Stack
                        w.modifyAmount(v.getAmount());
                    }
                }
            } else {
                list.add(v);
            }
        }

        for (Item v : list2) {
            if (list.contains(v)) {
                for (Item w : list) {
                    if (w == v) {
                        // Stack
                        w.modifyAmount(v.getAmount());
                    }
                }
            } else {
                list.add(v);
            }
        }

        return list;
    }
}
