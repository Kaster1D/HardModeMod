package com.hardmode.mixin;

import com.hardmode.HardmodeMod;
import com.hardmode.HardmodeManager;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.level.dimension.end.EnderDragonFight;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EnderDragonFight.class)
public class DragonKillMixin {

    @Inject(method = "setDragonKilled", at = @At("HEAD"))
    private void onDragonKilled(EnderDragon dragon, CallbackInfo ci) {
        if (!HardmodeMod.hardmodeActive) {
            activateHardmode();
        }
    }

    private void activateHardmode() {
        HardmodeMod.activateHardmode();
        HardmodeManager.setActive(true);
        HardmodeManager.save();

        if (HardmodeMod.getServer() != null) {
            for (ServerPlayer player : HardmodeMod.getServer().getPlayerList().getPlayers()) {
                sendHardmodeMessage(player);
            }
        }
    }

    private void sendHardmodeMessage(ServerPlayer player) {
        player.sendSystemMessage(Component.literal(""), false);
        player.sendSystemMessage(Component.literal("\u00a7c\u00a7l\u00a7k||| \u00a76\u00a7lHARDMODE ACTIVATED \u00a7c\u00a7l\u00a7k|||")
            .withStyle(ChatFormatting.DARK_RED, ChatFormatting.BOLD), false);
        player.sendSystemMessage(Component.literal("\u00a77Enemies are stronger. Loot is better. Forever.")
            .withStyle(ChatFormatting.GRAY), false);
        player.sendSystemMessage(Component.literal("\u00a7eGood luck, survivor.")
            .withStyle(ChatFormatting.YELLOW), false);
        player.sendSystemMessage(Component.literal(""), false);
    }
}
