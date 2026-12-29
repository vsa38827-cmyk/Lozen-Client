package com.lozen.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayDeque;
import java.util.Deque;

public final class LozenClient implements ClientModInitializer {
    private static KeyMapping openMenuKey;
    private static boolean leftWasDown;
    private static final Deque<Long> LEFT_CLICKS = new ArrayDeque<>();
    private static boolean hudEnabled = true;

    @Override
    public void onInitializeClient() {
        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.lozenclient.open_menu",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyMapping.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.consumeClick()) {
                if (client.screen == null) {
                    client.setScreen(new LozenMenuScreen());
                }
            }

            if (client.player == null || client.getWindow() == null) return;
            boolean leftDown = GLFW.glfwGetMouseButton(
                    client.getWindow().getWindow(), GLFW.GLFW_MOUSE_BUTTON_LEFT
            ) == GLFW.GLFW_PRESS;

            if (leftDown && !leftWasDown) {
                long now = System.currentTimeMillis();
                LEFT_CLICKS.addLast(now);
            }
            leftWasDown = leftDown;
            trimClicks();
        });

        HudElementRegistry.attachElementBefore(
                VanillaHudElements.CHAT,
                Identifier.fromNamespaceAndPath("lozenclient", "client_hud"),
                (graphics, deltaTracker) -> renderHud(graphics)
        );
    }

    private static void trimClicks() {
        long cutoff = System.currentTimeMillis() - 1000L;
        while (!LEFT_CLICKS.isEmpty() && LEFT_CLICKS.peekFirst() < cutoff) {
            LEFT_CLICKS.removeFirst();
        }
    }

    private static void renderHud(net.minecraft.client.gui.GuiGraphics graphics) {
        Minecraft client = Minecraft.getInstance();
        if (!hudEnabled || client.player == null || client.options.hideGui) return;

        int x = 8;
        int y = 8;
        graphics.fill(x - 4, y - 4, x + 112, y + 58, 0xA9101424);
        graphics.fill(x - 4, y - 4, x + 112, y - 2, 0xFF8B5CF6);

        graphics.drawString(client.font, "LOZEN CLIENT", x, y, 0xFFFFFFFF, false);
        graphics.drawString(client.font, "FPS: " + client.getFps(), x, y + 13, 0xFFB8C7FF, false);
        graphics.drawString(client.font, "CPS: " + LEFT_CLICKS.size(), x, y + 26, 0xFFB8C7FF, false);

        String keys = (client.options.keyUp.isDown() ? "W" : "·") + " " +
                (client.options.keyLeft.isDown() ? "A" : "·") + " " +
                (client.options.keyDown.isDown() ? "S" : "·") + " " +
                (client.options.keyRight.isDown() ? "D" : "·");
        graphics.drawString(client.font, "KEYS: " + keys, x, y + 39, 0xFFB8C7FF, false);
    }

    private static class LozenMenuScreen extends Screen {
        protected LozenMenuScreen() {
            super(Component.literal("LOZEN CLIENT"));
        }

        @Override
        public void render(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float delta) {
            this.renderTransparentBackground(graphics);
            int center = this.width / 2;
            graphics.fill(center - 105, this.height / 2 - 75, center + 105, this.height / 2 + 75, 0xEE101426);
            graphics.fill(center - 105, this.height / 2 - 75, center + 105, this.height / 2 - 72, 0xFF8B5CF6);
            graphics.drawCenteredString(this.font, "LOZEN CLIENT", center, this.height / 2 - 57, 0xFFFFFFFF);
            graphics.drawCenteredString(this.font, "Minecraft Java 1.21.11  |  Fabric", center, this.height / 2 - 37, 0xFFB8C7FF);
            graphics.drawCenteredString(this.font, "HUD: " + (hudEnabled ? "ON" : "OFF"), center, this.height / 2 - 7, 0xFFFFFFFF);
            graphics.drawCenteredString(this.font, "Press H to toggle HUD", center, this.height / 2 + 17, 0xFFB8C7FF);
            graphics.drawCenteredString(this.font, "Right Shift: open menu", center, this.height / 2 + 39, 0xFF9098B5);
            super.render(graphics, mouseX, mouseY, delta);
        }

        @Override
        public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
            if (keyCode == GLFW.GLFW_KEY_H) {
                hudEnabled = !hudEnabled;
                return true;
            }
            if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
                this.onClose();
                return true;
            }
            return super.keyPressed(keyCode, scanCode, modifiers);
        }

        @Override
        public boolean isPauseScreen() {
            return false;
        }
    }
}
