package de.nxy.addons;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public final class NXYAddons implements ClientModInitializer {
    static KeyBinding menuKey;

    @Override
    public void onInitializeClient() {
        AddonConfig.load();
        menuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.nxy_addons.open_menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT,
            KeyBinding.Category.MISC
        ));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (menuKey.wasPressed()) client.setScreen(new NXYMenuScreen());
            AutoFarm.tick(client);
        });
    }
}
