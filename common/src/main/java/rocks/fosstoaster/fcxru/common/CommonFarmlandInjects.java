package rocks.fosstoaster.fcxru.common;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.satisfy.farm_and_charm.core.registry.ObjectRegistry;
import net.satisfy.farm_and_charm.platform.PlatformHelper;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Iterator;

public class CommonFarmlandInjects {
    public static void injectWaterSprinklerCheck(LevelReader levelReader, BlockPos blockPos, CallbackInfoReturnable<Boolean> cir) {
        int range = PlatformHelper.getWaterSprinklerRange();
        Iterator<BlockPos> var2 = BlockPos.betweenClosed(blockPos.offset(-range, 1, -range), blockPos.offset(range, 1, range)).iterator();

        BlockPos blockPos2;
        do {
            if (!var2.hasNext()) {
                return;
            }
            blockPos2 = var2.next();
        } while (!levelReader.getBlockState(blockPos2).is(ObjectRegistry.WATER_SPRINKLER.get()));
        cir.setReturnValue(true);
    }

    public static void farm_and_charm$preventTrampleWithDungarees(Level level, BlockState state, BlockPos pos, Entity entity, float fallDistance, CallbackInfo ci) {
        if (!(entity instanceof Player player)) return;

        ItemStack legs = player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.LEGS);
        if (legs.getItem() == ObjectRegistry.DUNGAREES.get()) {
            ci.cancel();
        }
    }
}
