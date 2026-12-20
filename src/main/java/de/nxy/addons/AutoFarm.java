package de.nxy.addons;

import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.registry.Registries;

final class AutoFarm {
    static boolean enabled = false;

    static void tick(MinecraftClient client) {
        if (!enabled || client.player == null || client.world == null ||
            client.interactionManager == null) return;
        if (!(client.crosshairTarget instanceof BlockHitResult hit) ||
            hit.getType() != HitResult.Type.BLOCK) return;

        BlockPos pos = hit.getBlockPos();
        BlockState state = client.world.getBlockState(pos);
        String id = Registries.BLOCK.getId(state.getBlock()).toString();
        if (!AddonConfig.farmBlocks.contains(id)) return;

        Direction side = hit.getSide();
        client.interactionManager.attackBlock(pos, side);
        client.player.swingHand(net.minecraft.util.Hand.MAIN_HAND);
    }

    private AutoFarm() {}
}
