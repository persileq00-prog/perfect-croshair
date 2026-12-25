package pl.celownik.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import pl.celownik.Celownik;

import java.util.function.Function;

@Mixin(InGameHud.class)
public class InGameHudMixin {
    private static final Identifier CELOWNIK_TEXTURE =
            Identifier.of("celownik", "textures/gui/celownik.png");

    // Podmienia tylko sam celownik. Wskaźnik ataku, F3 i tryb widza zostają jak w grze.
    @Redirect(
            method = "renderCrosshair",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Ljava/util/function/Function;Lnet/minecraft/util/Identifier;IIII)V"))
    private void celownik$draw(DrawContext context, Function<Identifier, RenderLayer> layers,
                               Identifier sprite, int x, int y, int width, int height) {
        if (Celownik.enabled && sprite.getPath().equals("hud/crosshair")) {
            context.drawTexture(RenderLayer::getGuiTextured, CELOWNIK_TEXTURE,
                    (context.getScaledWindowWidth() - 16) / 2,
                    (context.getScaledWindowHeight() - 16) / 2,
                    0.0F, 0.0F, 16, 16, 16, 16);
        } else {
            context.drawGuiTexture(layers, sprite, x, y, width, height);
        }
    }
}
