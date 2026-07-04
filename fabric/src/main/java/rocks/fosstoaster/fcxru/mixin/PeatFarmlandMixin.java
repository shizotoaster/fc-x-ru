package rocks.fosstoaster.fcxru.mixin;

import io.github.uhq_games.regions_unexplored.world.level.block.forest_dirt.PeatFarmBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import rocks.fosstoaster.fcxru.common.CommonFarmlandInjects;

@Mixin(PeatFarmBlock.class)
public class PeatFarmlandMixin {
    @Inject(method = "isNearWater", at = @At("HEAD"), remap = false, cancellable = true)
    private static void injectWaterSprinklerCheck(LevelReader levelReader, BlockPos blockPos, CallbackInfoReturnable<Boolean> cir) {
        CommonFarmlandInjects.injectWaterSprinklerCheck(levelReader, blockPos, cir);
    }

    @Inject(method = "fallOn", at = @At("HEAD"), cancellable = true)
    private void farm_and_charm$preventTrampleWithDungarees(Level level, BlockState state, BlockPos pos, Entity entity, float v, CallbackInfo ci) {
        CommonFarmlandInjects.farm_and_charm$preventTrampleWithDungarees(level, state, pos, entity, v, ci);
    }
}
