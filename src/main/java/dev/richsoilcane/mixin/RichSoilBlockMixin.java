package dev.richsoilcane.mixin;

import dev.richsoilcane.RichSoilCane;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.CommonHooks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "vectorwing.farmersdelight.common.block.RichSoilBlock", remap = false)
public abstract class RichSoilBlockMixin {
    private static final TagKey<Block> BOOSTABLE = TagKey.create(Registries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(RichSoilCane.MOD_ID, "boostable_by_rich_soil"));

    @Inject(method = "boostPlant", at = @At("HEAD"), cancellable = true, remap = false, require = 0)
    private static void richsoilcane$boost(BlockState state, BlockPos pos, ServerLevel level,
                                           CallbackInfoReturnable<Boolean> cir) {
        if (!state.is(BOOSTABLE)) return;
        if (!CommonHooks.canCropGrow(level, pos, state, true)) {
            cir.setReturnValue(false);
            return;
        }
        state.randomTick(level, pos, level.random);
        level.sendParticles(ParticleTypes.HAPPY_VILLAGER,
                pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 3, 0.25, 0.25, 0.25, 0.0);
        CommonHooks.fireCropGrowPost(level, pos, state);
        cir.setReturnValue(true);
    }
}
