package com.zimberkik.audiofollower;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(modid = AudioFollowerMod.MODID, name = AudioFollowerMod.NAME, version = AudioFollowerMod.VERSION, clientSideOnly = true)
public class AudioFollowerMod {
    public static final String MODID = "audiofollower";
    public static final String NAME = "Audio Follower";
    public static final String VERSION = "1.0.0";

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(new SoundEventHandler());
    }
}