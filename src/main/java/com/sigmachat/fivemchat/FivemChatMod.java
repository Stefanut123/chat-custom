package com.sigmachat.fivemchat;

import net.minecraftforge.fml.common.Mod;

/**
 * Clasa principala a mod-ului.
 * Nu face nimic in plus - toata logica e in ChatOverlayHandler.
 */
@Mod(FivemChatMod.MODID)
public class FivemChatMod {

    public static final String MODID = "fivemchat";

    public FivemChatMod() {
        // Momentan nu avem nevoie de nimic aici.
        // Handler-ul de mai jos se inregistreaza singur (e adnotat cu @Mod.EventBusSubscriber).
    }
}
