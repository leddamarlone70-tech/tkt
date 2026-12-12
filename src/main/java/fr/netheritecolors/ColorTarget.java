package fr.netheritecolors;

import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

/** Les 8 catégories personnalisables. L'ordre est utilisé dans le fichier de config : ne pas le changer. */
public enum ColorTarget {
    ARMOR("Armure", "netherite_helmet", "netherite_chestplate", "netherite_leggings", "netherite_boots"),
    SWORD("Épée", "netherite_sword"),
    AXE("Hache", "netherite_axe"),
    PICKAXE("Pioche", "netherite_pickaxe"),
    SHOVEL("Pelle", "netherite_shovel"),
    HOE("Houe", "netherite_hoe"),
    SPEAR("Spear", "netherite_spear"),
    MACE("Masse", "mace");

    public final String label;
    private final String[] ids;

    ColorTarget(String label, String... ids) {
        this.label = label;
        this.ids = ids;
    }

    public String[] itemIds() {
        return ids.clone();
    }

    public boolean matches(ItemStack stack) {
        if (stack.isEmpty()) return false;
        Identifier id = Registries.ITEM.getId(stack.getItem());
        if (!id.getNamespace().equals("minecraft")) return false;
        String path = id.getPath();
        for (String s : ids) {
            if (s.equals(path)) return true;
        }
        return false;
    }
}
