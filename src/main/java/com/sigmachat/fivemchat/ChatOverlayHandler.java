package com.sigmachat.fivemchat;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Interceptam desenarea chatului vanilla, il oprim, si il desenam noi
 * translat in coltul stanga-sus, cu un panou de fundal in stil "FiveM".
 *
 * IMPORTANT: chatul ramane 100% functional (istoric, comenzi, tab-complete,
 * scroll, linkuri clickabile) - doar pozitia si fundalul sunt schimbate.
 * Marimea/opacitatea de baza inca se regleaza din Options > Chat Settings,
 * pentru ca folosim chat.getWidth()/getHeight() din vanilla.
 */
@Mod.EventBusSubscriber(modid = FivemChatMod.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class ChatOverlayHandler {

    // ====== AICI REGLEZI POZITIA SI STILUL ======
    private static final int OFFSET_X = 6;      // distanta fata de marginea din stanga
    private static final int OFFSET_Y = 6;       // distanta fata de marginea de sus
    private static final int PANEL_PADDING = 4;  // cat de mare e "cardul" din spatele chatului

    private static final int PANEL_BG_COLOR = 0x99101014;   // negru semi-transparent (stil FiveM)
    private static final int PANEL_ACCENT_COLOR = 0xFF3DAAFF; // bara albastra din stanga
    // ==============================================

    @SubscribeEvent
    public static void onRenderChat(RenderGuiOverlayEvent.Pre event) {
        if (event.getOverlay() != VanillaGuiOverlay.CHAT_PANEL.type()) {
            return;
        }

        // Oprim randarea normala (din stanga-jos)
        event.setCanceled(true);

        Minecraft mc = Minecraft.getInstance();
        ChatComponent chat = mc.gui.getChat();
        GuiGraphics graphics = event.getGuiGraphics();

        int chatWidth = chat.getWidth();
        int chatHeight = chat.getHeight();

        // --- Panoul de fundal, stil "card" FiveM ---
        int panelX = OFFSET_X - PANEL_PADDING;
        int panelY = OFFSET_Y - PANEL_PADDING;
        int panelW = chatWidth + PANEL_PADDING * 2;
        int panelH = chatHeight + PANEL_PADDING * 2;

        graphics.fill(panelX, panelY, panelX + panelW, panelY + panelH, PANEL_BG_COLOR);
        graphics.fill(panelX, panelY, panelX + 3, panelY + panelH, PANEL_ACCENT_COLOR);

        // --- Translatam chatul vanilla din stanga-jos in stanga-sus ---
        int screenHeight = mc.getWindow().getGuiScaledHeight();
        int vanillaBottomY = screenHeight - 40; // punctul aprox unde ancoreaza vanilla (ajusteaza daca nu pica exact)
        int desiredBottomY = OFFSET_Y + chatHeight;
        int translateY = desiredBottomY - vanillaBottomY;

        boolean focused = mc.screen instanceof ChatScreen;

        graphics.pose().pushPose();
        graphics.pose().translate(0, translateY, 0);
        chat.render(graphics, mc.gui.getGuiTicks(), 0, 0, focused);
        graphics.pose().popPose();
    }
}
