package fr.netheritecolors;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.item.ItemStack;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

/** Couleurs choisies (RGB, -1 = couleur d'origine), sauvegardées dans config/netherite_colors.txt. */
public final class ColorConfig {
    private ColorConfig() {}

    public static final ColorTarget[] TARGETS = ColorTarget.values();
    public static final int[] COLORS = new int[TARGETS.length];

    static {
        load();
    }

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("netherite_colors.txt");
    }

    /** Couleur RGB à utiliser pour cet objet, ou -1 si on ne touche à rien. */
    public static int colorFor(ItemStack stack) {
        for (int i = 0; i < TARGETS.length; i++) {
            if (COLORS[i] >= 0 && TARGETS[i].matches(stack)) return COLORS[i];
        }
        return -1;
    }

    public static void load() {
        Arrays.fill(COLORS, -1);
        try {
            Path f = file();
            if (Files.exists(f)) {
                String[] parts = Files.readString(f).trim().split(",");
                for (int i = 0; i < Math.min(COLORS.length, parts.length); i++) {
                    COLORS[i] = Integer.parseInt(parts[i].trim());
                }
            }
        } catch (Exception ignored) {
        }
    }

    public static void save() {
        try {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < COLORS.length; i++) {
                if (i > 0) sb.append(',');
                sb.append(COLORS[i]);
            }
            Files.writeString(file(), sb.toString());
        } catch (Exception ignored) {
        }
    }
}
