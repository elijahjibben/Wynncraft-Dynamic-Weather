package com.jibben.wynncraftdynamicweather.mixin;

import com.jibben.wynncraftdynamicweather.WynncraftDynamicWeather;
import com.jibben.wynncraftdynamicweather.config.WeatherType;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Level.class)
public abstract class ForceWeatherMixin {
    @ModifyReturnValue(at = @At("RETURN"), method = "getRainLevel")
    public float changeToRain(float original) {
        if (!WynncraftDynamicWeather.config.enableMod) {
            return original;
        }
        else if (WynncraftDynamicWeather.getWeatherType() == WeatherType.CLEAR) {
            return 0F;
        }
        else if (WynncraftDynamicWeather.getWeatherType() == WeatherType.RAIN || WynncraftDynamicWeather.getWeatherType() == WeatherType.THUNDER) {
            return 1.0F;
        }
        else return original;
    }

    @ModifyReturnValue(at = @At("RETURN"), method = "getThunderLevel")
    public float changeToThunder(float original) {
        if (!WynncraftDynamicWeather.config.enableMod) {
            return original;
        }
        else if (WynncraftDynamicWeather.getWeatherType() == WeatherType.CLEAR) {
            return 0F;
        }
        else if (WynncraftDynamicWeather.getWeatherType() == WeatherType.THUNDER) {
            return 1.0F;
        }
        else return original;
    }

    @ModifyReturnValue(method = "getHeight(Lnet/minecraft/world/level/levelgen/Heightmap$Types;II)I", at = @At("RETURN"))
    private int ignoreWeatherBarriers(int height, Heightmap.Types type, int x, int z) {
        if (type != Heightmap.Types.MOTION_BLOCKING || WynncraftDynamicWeather.config == null
                || !WynncraftDynamicWeather.config.enableMod || WynncraftDynamicWeather.getWeatherType() == WeatherType.CLEAR) {
            return height;
        }

        Level level = (Level) (Object) this;
        int bottom = level.getMinY();
        if (!level.isClientSide() || height <= bottom) {
            return height;
        }

        // The heightmap points one block above the surface. Only scan below a barrier.
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos(x, height - 1, z);
        if (!level.getBlockState(pos).is(Blocks.BARRIER)) {
            return height;
        }

        for (int y = height - 2; y >= bottom; y--) {
            BlockState state = level.getBlockState(pos.set(x, y, z));
            if (!state.is(Blocks.BARRIER) && type.isOpaque().test(state)) {
                return y + 1;
            }
        }
        return bottom;
    }
}
