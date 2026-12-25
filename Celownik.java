package pl.celownik;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Celownik implements ClientModInitializer {
    public static boolean enabled = true;

    private static final Path CONFIG = FabricLoader.getInstance().getConfigDir().resolve("celownik.txt");

    @Override
    public void onInitializeClient() {
        load();

        // Przycisk "Celownik" w lewym górnym rogu menu pauzy (ESC)
        ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
            if (screen instanceof GameMenuScreen) {
                Screens.getButtons(screen).add(ButtonWidget
                        .builder(Text.literal("Celownik"), button -> client.setScreen(new CelownikScreen(screen)))
                        .dimensions(8, 8, 80, 20)
                        .build());
            }
        });
    }

    private static void load() {
        try {
            if (Files.exists(CONFIG)) {
                enabled = !Files.readString(CONFIG).trim().equals("false");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void toggle() {
        enabled = !enabled;
        try {
            Files.writeString(CONFIG, Boolean.toString(enabled));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
