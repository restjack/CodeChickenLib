package codechicken.lib.fluid;

import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.event.DefaultDataComponentsBoundEvent;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidType;

public class FluidUtils {

    public static int B = FluidType.BUCKET_VOLUME;
    public static FluidStack water = FluidStack.EMPTY;
    public static FluidStack lava = FluidStack.EMPTY;

    public static void onComponentsBound(DefaultDataComponentsBoundEvent event) {
        if (!event.shouldUpdateStaticData()) return;
        water = new FluidStack(Fluids.WATER, FluidType.BUCKET_VOLUME);
        lava = new FluidStack(Fluids.LAVA, FluidType.BUCKET_VOLUME);
    }

    public static int getLuminosity(FluidStack stack, double density) {
        if (stack.isEmpty()) {
            return 0;
        }
        Fluid fluid = stack.getFluid();
        FluidType type = fluid.getFluidType();
        int light = type.getLightLevel(stack);
        if (type.isLighterThanAir()) {
            light = (int) (light * density);
        }
        return light;
    }
}
