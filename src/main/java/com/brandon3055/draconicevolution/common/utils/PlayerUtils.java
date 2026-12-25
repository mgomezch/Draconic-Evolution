package com.brandon3055.draconicevolution.common.utils;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.eventhandler.Event;

public class PlayerUtils {

    public static boolean isOp(String paramString) {
        MinecraftServer localMinecraftServer = FMLCommonHandler.instance().getMinecraftServerInstance();
        paramString = paramString.trim();
        for (String str : localMinecraftServer.getConfigurationManager().func_152606_n()) {
            if (paramString.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    /** Whether the block is loaded, close enough to click and not spawn protected. */
    public static boolean canReachBlock(EntityPlayer player, int x, int y, int z) {
        return player.getDistanceSq(x + 0.5, y + 0.5, z + 0.5) <= 64 && player.worldObj.blockExists(x, y, z)
                && player.worldObj.canMineBlock(player, x, y, z);
    }

    /** Whether the player could right click the block right now. */
    public static boolean canUseBlock(EntityPlayer player, int x, int y, int z) {
        if (!canReachBlock(player, x, y, z)) return false;
        PlayerInteractEvent event = ForgeEventFactory
                .onPlayerInteract(player, PlayerInteractEvent.Action.RIGHT_CLICK_BLOCK, x, y, z, 1, player.worldObj);
        return !event.isCanceled() && event.useBlock != Event.Result.DENY;
    }
}
