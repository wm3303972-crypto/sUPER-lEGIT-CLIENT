package de.nxy.addons;

import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.LinkedHashSet;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

final class NXYMenuScreen extends Screen {
    private TextFieldWidget blockField;
    private String status = "Block-IDs: z.B. minecraft:stone";

    NXYMenuScreen() {
        super(Text.literal("NXY Client"));
    }

    @Override
    protected void init() {
        int center = width / 2;
        int top = height / 2 - 75;

        addDrawableChild(ButtonWidget.builder(farmLabel(), button -> {
            AutoFarm.enabled = !AutoFarm.enabled;
            button.setMessage(farmLabel());
        }).dimensions(center - 105, top, 210, 20).build());

        blockField = new TextFieldWidget(textRenderer, center - 105, top + 36, 210, 20,
            Text.literal("Block-ID"));
        blockField.setMaxLength(128);
        blockField.setPlaceholder(Text.literal("minecraft:diamond_ore"));
        addDrawableChild(blockField);

        addDrawableChild(ButtonWidget.builder(Text.literal("Block hinzufügen"), button -> {
            String id = blockField.getText().trim();
            if (id.matches("[a-z0-9_.-]+:[a-z0-9_./-]+")) {
                List<String> ids = new ArrayList<>(AddonConfig.farmBlocks);
                if (!ids.contains(id)) ids.add(id);
                AddonConfig.farmBlocks = Collections.unmodifiableSet(new LinkedHashSet<>(ids));
                saveBlocks(ids);
                status = "Hinzugefügt: " + id;
                blockField.setText("");
            } else {
                status = "Ungültige ID, z.B. minecraft:stone";
            }
        }).dimensions(center - 105, top + 62, 210, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Schließen"), button -> close())
            .dimensions(center - 105, top + 96, 210, 20).build());
    }

    private Text farmLabel() {
        return Text.literal("Auto Farm: " + (AutoFarm.enabled ? "AN" : "AUS"));
    }

    private void saveBlocks(List<String> ids) {
        try {
            Files.writeString(FabricLoader.getInstance().getConfigDir()
                .resolve("nxy-addons-blocks.txt"), String.join("\n", ids));
        } catch (IOException e) {
            status = "Speichern fehlgeschlagen: " + e.getMessage();
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, height / 2 - 100, 0xFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal(status), width / 2,
            height / 2 + 55, 0xAAAAAA);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("Öffnen: Right Shift"),
            width / 2, height / 2 + 70, 0x777777);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
