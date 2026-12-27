package attdebug;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public final class TraceSmoke {
    public static void main(String[] args) throws ReflectiveOperationException {
        var previous = System.err;
        var output = new ByteArrayOutputStream();
        try (var capture = new PrintStream(output)) {
            System.setErr(capture);
            new PortingLibFluidsTraceMod().onInitialize();
            for (var mixin : new Object[] {new attdebug.mixin.BaseFlowingFluidMixin() {},
                                         new attdebug.mixin.ForgeFlowingFluidMixin() {}}) {
                var handler = mixin.getClass().getSuperclass().getDeclaredMethod("onConstruct", CallbackInfo.class);
                handler.setAccessible(true);
                handler.invoke(mixin, new CallbackInfo("init", false));
            }
        } finally {
            System.setErr(previous);
        }
        String trace = output.toString();
        if (!trace.contains("BaseFlowingFluid not found") || !trace.contains("Constructed BaseFlowingFluid")
                || !trace.contains("Constructed ForgeFlowingFluid") || !trace.contains("at attdebug.TraceSmoke.main")) {
            throw new AssertionError(trace);
        }
        System.out.println("Missing dependency diagnostic and both constructor callbacks passed");
    }
}
