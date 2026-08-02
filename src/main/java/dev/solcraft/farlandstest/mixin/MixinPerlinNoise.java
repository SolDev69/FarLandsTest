package dev.solcraft.farlandstest.mixin;

import net.minecraft.world.level.levelgen.synth.GradientNoise;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GradientNoise.class)
public class MixinPerlinNoise {

    @Inject(method = "wrap", at = @At(value = "RETURN", target = "Ljava/lang/Math;floor(D)D"), cancellable = true)
    private static void wrap(double value, CallbackInfoReturnable<Double> cir) {
        cir.setReturnValue(value);
    }
}