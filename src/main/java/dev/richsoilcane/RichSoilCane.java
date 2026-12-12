package dev.richsoilcane;

import com.mojang.logging.LogUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.CommonHooks;
import org.slf4j.Logger;

@Mod(RichSoilCane.MOD_ID)
public class RichSoilCane {
    public static final String MOD_ID = "rich_soil_cane";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final TagKey<Block> BOOSTABLE = TagKey.create(Registries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "boostable_by_rich_soil"));

    private static boolean loggedBoost = false;

    public RichSoilCane() {
        LOGGER.info("[rich_soil_cane] loaded");
    }

    public static boolean handles(BlockState state) {
        return state.is(BOOSTABLE);
    }

    public static boolean boost(ServerLevel level, BlockPos pos, BlockState state) {
        if (!CommonHooks.canCropGrow(level, pos, state, true)) return false;
        if (!loggedBoost) {
            loggedBoost = true;
            LOGGER.info("[rich_soil_cane] mixin is working: Rich Soil boosted {} at {}", state.getBlock(), pos);
        }
        state.randomTick(level, pos, level.random);
        level.sendParticles(ParticleTypes.HAPPY_VILLAGER,
                pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 3, 0.25, 0.25, 0.25, 0.0);
        CommonHooks.fireCropGrowPost(level, pos, state);
        return true;
    }
}
