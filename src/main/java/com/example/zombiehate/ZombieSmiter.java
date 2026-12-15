package com.example.zombiehate;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.StandingSignBlock;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignText;
import net.minecraft.world.level.block.state.BlockState;

public final class ZombieSmiter {

    private ZombieSmiter() {}

    public static void smite(ServerLevel level, Entity zombie) {
        BlockPos pos = zombie.blockPosition();
        float yaw = zombie.getYRot();

        // Kill it (normal death animation), with a hard fallback.
        zombie.hurt(level.damageSources().genericKill(), Float.MAX_VALUE);
        if (zombie.isAlive()) {
            zombie.kill();
        }

        placeSign(level, pos, yaw);
    }

    private static void placeSign(ServerLevel level, BlockPos origin, float yaw) {
        int rotation = Mth.floor((yaw + 180.0F) * 16.0F / 360.0F + 0.5F) & 15;
        BlockState sign = Blocks.OAK_SIGN.defaultBlockState()
                .setValue(StandingSignBlock.ROTATION, rotation);

        // Try the zombie's own block first, then search a few blocks down for ground.
        for (int dy = 1; dy >= -5; dy--) {
            BlockPos p = origin.offset(0, dy, 0);
            if (level.getBlockState(p).canBeReplaced() && sign.canSurvive(level, p)) {
                level.setBlock(p, sign, Block.UPDATE_ALL);
                writeText(level, p, sign);
                return;
            }
        }
    }

    private static void writeText(ServerLevel level, BlockPos p, BlockState state) {
        if (level.getBlockEntity(p) instanceof SignBlockEntity be) {
            SignText text = new SignText()
                    .setMessage(0, Component.literal("We dont like"))
                    .setMessage(1, Component.literal("zombies"));
            be.setText(text, true);
            be.setWaxed(true); // stops players from editing it
            be.setChanged();
            level.sendBlockUpdated(p, state, state, Block.UPDATE_ALL);
        }
    }
}
