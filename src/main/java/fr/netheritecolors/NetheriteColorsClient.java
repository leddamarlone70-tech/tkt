package fr.netheritecolors;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.client.MinecraftClient;

public class NetheriteColorsClient implements ClientModInitializer {
    public static final String MOD_ID = "netherite_colors";

    @Override
    public void onInitializeClient() {
        // Secours si Mod Menu n'est pas installé : /couleurs ouvre la même interface
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
                dispatcher.register(ClientCommandManager.literal("couleurs").executes(ctx -> {
                    MinecraftClient mc = ctx.getSource().getClient();
                    mc.send(() -> mc.setScreen(new ColorScreen(null)));
                    return 1;
                })));
    }
}
