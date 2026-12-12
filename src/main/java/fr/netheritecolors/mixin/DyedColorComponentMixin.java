package fr.netheritecolors.mixin;

import fr.netheritecolors.ColorConfig;
import net.minecraft.component.type.DyedColorComponent;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Le jeu appelle DyedColorComponent.getColor(...) pour teinter les icônes/objets (tint "dye")
 * et les couches d'armure "dyeable". On y renvoie la couleur choisie pour les objets netherite,
 * sans rien modifier sur l'objet : c'est 100% visuel et local.
 */
@Mixin(DyedColorComponent.class)
public abstract class DyedColorComponentMixin {

    @Inject(method = "getColor(Lnet/minecraft/item/ItemStack;I)I", at = @At("HEAD"), cancellable = true)
    private static void netheriteColors$override(ItemStack stack, int defaultColor, CallbackInfoReturnable<Integer> cir) {
        int rgb = ColorConfig.colorFor(stack);
        if (rgb >= 0) {
            cir.setReturnValue(0xFF000000 | rgb);
        }
    }
}
