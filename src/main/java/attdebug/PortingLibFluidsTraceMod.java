package attdebug;

import net.fabricmc.api.ModInitializer;

public final class PortingLibFluidsTraceMod implements ModInitializer {
    @Override
    public void onInitialize() {
        String target = "io.github.fabricators_of_create.porting_lib.fluids.BaseFlowingFluid";
        try {
            Class<?> fluid = Class.forName(target, false, getClass().getClassLoader());
            for (var constructor : fluid.getDeclaredConstructors()) {
                System.err.println("[attdebug] Constructor: " + constructor);
            }
        } catch (ClassNotFoundException missing) {
            System.err.println("[attdebug] BaseFlowingFluid not found. Check your Porting Lib installation.");
        }
    }

    public static void trace(String type) {
        new Exception("[attdebug] Constructed " + type).printStackTrace(System.err);
    }
}
