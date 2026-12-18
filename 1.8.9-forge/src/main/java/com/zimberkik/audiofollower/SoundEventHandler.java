package com.zimberkik.audiofollower;

import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.audio.SoundManager;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import org.lwjgl.input.Keyboard;

public class SoundEventHandler {
    private boolean keyWasDown = false;

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        boolean isKeyDown = Keyboard.isKeyDown(Keyboard.KEY_F9);

        // Срабатывает только в момент нажатия (отсекаем зажатие)
        if (isKeyDown && !keyWasDown) {
            reloadAudio();
        }
        keyWasDown = isKeyDown;
    }

    private void reloadAudio() {
        Minecraft mc = Minecraft.getMinecraft();
        try {
            SoundHandler soundHandler = mc.getSoundHandler();
            SoundManager soundManager = ReflectionHelper.getPrivateValue(
                SoundHandler.class, soundHandler, "sndManager", "field_147694_f"
            );

            if (soundManager != null) {
                soundManager.reloadSoundSystem();
                // Никаких сообщений в чат больше нет!
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}