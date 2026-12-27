package attdebug.mixin;

import attdebug.PortingLibFluidsTraceMod;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "io.github.fabricators_of_create.porting_lib.fluids.ForgeFlowingFluid", remap = false)
public abstract class ForgeFlowingFluidMixin {
    @Inject(method = "<init>", at = @At("RETURN"), require = 1)
    private void onConstruct(CallbackInfo ci) {
        PortingLibFluidsTraceMod.trace("ForgeFlowingFluid");
    }
}
