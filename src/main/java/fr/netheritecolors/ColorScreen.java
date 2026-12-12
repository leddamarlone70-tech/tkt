package fr.netheritecolors;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;

public class ColorScreen extends Screen {
    private final Screen parent;
    private int selected = 0;
    private int r, g, b;
    private final List<ItemStack> previews = new ArrayList<>();

    public ColorScreen(Screen parent) {
        super(Text.literal("Couleurs Netherite"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int[] colors = ColorConfig.COLORS;
        int left = width / 2 - 150;
        int top = 30;

        for (int i = 0; i < ColorConfig.TARGETS.length; i++) {
            final int idx = i;
            String prefix = (i == selected) ? "> " : "";
            addDrawableChild(ButtonWidget.builder(Text.literal(prefix + ColorConfig.TARGETS[i].label), btn -> {
                selected = idx;
                clearAndInit();
            }).dimensions(left, top + i * 22, 90, 20).build());
        }

        int c = colors[selected] < 0 ? 0xFFFFFF : colors[selected];
        r = (c >> 16) & 0xFF;
        g = (c >> 8) & 0xFF;
        b = c & 0xFF;

        int sx = left + 100;
        addDrawableChild(new ChannelSlider(sx, top, 200, 20, "Rouge", r, v -> { r = v; commit(); }));
        addDrawableChild(new ChannelSlider(sx, top + 24, 200, 20, "Vert", g, v -> { g = v; commit(); }));
        addDrawableChild(new ChannelSlider(sx, top + 48, 200, 20, "Bleu", b, v -> { b = v; commit(); }));

        addDrawableChild(ButtonWidget.builder(Text.literal("Réinitialiser (couleur d'origine)"), btn -> {
            ColorConfig.COLORS[selected] = -1;
            clearAndInit();
        }).dimensions(sx, top + 132, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Terminé"), btn -> close())
                .dimensions(sx, top + 158, 200, 20).build());

        previews.clear();
        for (String id : ColorConfig.TARGETS[selected].itemIds()) {
            Item item = Registries.ITEM.get(Identifier.of("minecraft", id));
            previews.add(new ItemStack(item));
        }
    }

    private void commit() {
        ColorConfig.COLORS[selected] = (r << 16) | (g << 8) | b;
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);

        ctx.drawTextWithShadow(textRenderer, title, width / 2 - textRenderer.getWidth(title) / 2, 12, 0xFFFFFFFF);

        int sx = width / 2 - 50;
        int sy = 30 + 76;
        int c = ColorConfig.COLORS[selected];
        int shown = c < 0 ? 0xFFFFFF : c;
        ctx.fill(sx - 1, sy - 1, sx + 201, sy + 25, 0xFFFFFFFF);
        ctx.fill(sx, sy, sx + 200, sy + 24, 0xFF000000 | shown);
        if (c < 0) {
            Text t = Text.literal("Couleur d'origine");
            ctx.drawTextWithShadow(textRenderer, t, sx + 100 - textRenderer.getWidth(t) / 2, sy + 8, 0xFF000000);
        }

        // aperçu en direct des objets (la couleur passe par le mixin)
        int total = previews.size() * 20;
        int ix = sx + 100 - total / 2;
        for (int i = 0; i < previews.size(); i++) {
            ctx.drawItem(previews.get(i), ix + i * 20, sy + 30);
        }
    }

    @Override
    public void removed() {
        ColorConfig.save();
    }

    @Override
    public void close() {
        client.setScreen(parent);
    }
}
