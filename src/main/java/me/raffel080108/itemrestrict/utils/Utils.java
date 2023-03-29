package me.raffel080108.itemrestrict.utils;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public final class Utils {
    public int getCurrentAmount(Material material, ItemStack[] items) {
        int currentAmount = 0;
        for (ItemStack item : items) {
            if (item == null)
                continue;
            if (item.getType().equals(material))
                currentAmount += item.getAmount();
        }
        return currentAmount;
    }
}
