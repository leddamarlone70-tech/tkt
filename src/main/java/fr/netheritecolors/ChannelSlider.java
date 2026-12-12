package fr.netheritecolors;

import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.text.Text;

import java.util.function.IntConsumer;

public class ChannelSlider extends SliderWidget {
    private final String label;
    private final IntConsumer onChange;

    public ChannelSlider(int x, int y, int width, int height, String label, int initial, IntConsumer onChange) {
        super(x, y, width, height, Text.empty(), initial / 255.0);
        this.label = label;
        this.onChange = onChange;
        updateMessage();
    }

    @Override
    protected void updateMessage() {
        setMessage(Text.literal(label + " : " + (int) Math.round(value * 255)));
    }

    @Override
    protected void applyValue() {
        onChange.accept((int) Math.round(value * 255));
    }
}
