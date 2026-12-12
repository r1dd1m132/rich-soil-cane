package dev.richsoilcane.mixin;

import dev.richsoilcane.RichSoilCane;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "vectorwing.farmersdelight.common.block.RichSoilBlock", remap = false)
public abstract class RichSoilBlockMixin {

    @Inject(method = "boostPlant", at = @At("HEAD"), cancellable = true, remap = false, require = 0)
    private static void richsoilcane$boost(BlockState state, BlockPos pos, ServerLevel level,
                                           CallbackInfoReturnable<Boolean> cir) {
        if (!RichSoilCane.handles(state)) return;
        cir.setReturnValue(RichSoilCane.boost(level, pos, state));
    }
}
