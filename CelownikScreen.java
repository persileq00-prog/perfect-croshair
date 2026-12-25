package pl.celownik;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class CelownikScreen extends Screen {
    private final Screen parent;

    public CelownikScreen(Screen parent) {
        super(Text.literal("Celownik"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        addDrawableChild(ButtonWidget
                .builder(label(), button -> {
                    Celownik.toggle();
                    button.setMessage(label());
                })
                .dimensions(width / 2 - 75, height / 2 - 10, 150, 20)
                .build());
    }

    private static Text label() {
        return Text.literal("Celownik: " + (Celownik.enabled ? "ON" : "OFF"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, height / 2 - 30, 0xFFFFFF);
    }

    @Override
    public void close() {
        client.setScreen(parent);
    }
}
