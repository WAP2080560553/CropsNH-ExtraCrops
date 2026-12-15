package com.cropsnhextra.utility;

import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;

import bartworks.system.material.Werkstoff;
import bartworks.system.material.WerkstoffLoader;
import gregtech.api.enums.Materials;

/**
 * Resolves the {@link FluidStack} a berry yields.
 *
 * <p>
 * Eleven of the fifteen products this addon grows are ordinary GregTech materials, so {@code Materials.getGas(amount)}
 * or {@code getFluid(amount)} is enough. Neon, krypton, xenon and oganesson are not: GregTech never defines them as
 * {@code Materials} constants, they live in BartWorks' {@code WerkstoffLoader} instead. {@code Werkstoff.getFluidOrGas}
 * reads the fluid out of {@code WerkstoffLoader.fluids}, which the same mod fills during its own pre-init, so by
 * {@code postInit} (when this addon's recipes are built) every entry is present.
 *
 * <p>
 * The two paths are kept apart on purpose rather than folded into one "give me a gas by name" helper, because the
 * {@code Materials} path can silently return {@code null} for a material that has no gas, and a null fluid output would
 * turn a recipe into a no-op instead of failing. {@link #of(Materials)} therefore throws, which is what we want: a
 * missing fluid is a load-order bug and should be loud.
 */
public final class ExtraGasFluids {

    private ExtraGasFluids() {}

    /**
     * The fluid a material is stored as, whichever state GregTech registered it in.
     *
     * <p>
     * Most of the berries' products are real gases and {@code getGas} finds them, but benzene is not one of them, and
     * neither are the two refinery fuels: GregTech builds those with {@code addFluid()} rather than {@code addGas()}, so
     * they have no {@code mGas} at all and {@code getGas} returns null. Falling back to {@code getFluid} keeps them
     * working without special-casing them at the call site, and the fallback cannot mask a real mistake, because a
     * material with neither state still throws.
     *
     * @throws IllegalStateException if the material has neither a gas nor a liquid, which means the recipe would be
     *                               empty.
     */
    public static FluidStack of(Materials material, int amount) {
        FluidStack gas = material.getGas(amount);
        if (gas != null) {
            return gas;
        }
        FluidStack fluid = material.getFluid(amount);
        if (fluid != null) {
            return fluid;
        }
        throw new IllegalStateException(
            "Material " + material.mName + " has no gas or fluid; the recipe for its berry would be empty");
    }

    /**
     * Gas of a BartWorks werkstoff, used for the four noble gases GregTech does not know.
     *
     * <p>
     * {@code Werkstoff.getFluidOrGas} wraps a {@code Objects.requireNonNull} around the map lookup, so a werkstoff
     * without a fluid fails loudly here too rather than producing an empty recipe.
     */
    public static FluidStack of(Werkstoff werkstoff, int amount) {
        return werkstoff.getFluidOrGas(amount);
    }

    /**
     * Fluid registered by a mod under a plain name rather than as a GregTech material.
     *
     * <p>
     * GoodGenerator's combustion promoter is not a {@code Materials} constant nor a werkstoff; its fluid is only
     * registered in the fluid registry. Looking it up by name is the only route, and a null result still fails loudly
     * instead of producing an empty recipe.
     *
     * @throws IllegalStateException if no fluid is registered under that name.
     */
    public static FluidStack byName(String fluidName, int amount) {
        FluidStack fluid = FluidRegistry.getFluidStack(fluidName, amount);
        if (fluid != null) {
            return fluid;
        }
        throw new IllegalStateException(
            "Fluid " + fluidName + " is not registered; the recipe for its berry would be empty");
    }
}
