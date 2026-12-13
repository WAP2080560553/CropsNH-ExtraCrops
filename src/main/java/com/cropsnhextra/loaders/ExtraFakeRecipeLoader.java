package com.cropsnhextra.loaders;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import net.minecraft.item.ItemStack;
import net.minecraft.util.StatCollector;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.oredict.OreDictionary;

import com.cropsnhextra.crops.ExtraCrops;
import com.cropsnhextra.reference.ExtraReference;
import com.gtnewhorizon.cropsnh.api.ICropCard;
import com.gtnewhorizon.cropsnh.api.ICropMutation;
import com.gtnewhorizon.cropsnh.farming.SeedStats;
import com.gtnewhorizon.cropsnh.farming.registries.MutationRegistry;
import com.gtnewhorizon.cropsnh.recipes.CropsNHGTRecipeMaps;
import com.gtnewhorizon.cropsnh.reference.Constants;
import com.gtnewhorizon.cropsnh.reference.Names;
import com.gtnewhorizon.cropsnh.tileentity.singleblock.MTECropBreeder;
import com.gtnewhorizon.cropsnh.tileentity.singleblock.MTECropGeneExtractor;
import com.gtnewhorizon.cropsnh.tileentity.singleblock.MTECropSynthesizer;
import com.gtnewhorizon.cropsnh.tileentity.singleblock.MTESeedGenerator;
import com.gtnewhorizon.cropsnh.utility.LogHelper;

import gregtech.api.enums.GTValues;
import gregtech.api.enums.ItemList;
import gregtech.api.enums.Materials;
import gregtech.api.util.GTRecipe;
import gregtech.api.util.GTRecipeBuilder;
import gregtech.api.util.GTUtility;
import gregtech.common.items.behaviors.BehaviourDataOrb;
import it.unimi.dsi.fastutil.objects.Object2FloatMap;

/**
 * Rebuilds the four fake NEI recipes CropsNH uses for its crop machines, restricted to this addon's crops.
 *
 * <p>
 * Why this is needed at all: {@code MTESeedGenerator}, {@code MTECropBreeder}, {@code MTECropGeneExtractor} and
 * {@code MTECropSynthesizer} resolve their work by looking a crop up in a fake recipe map, not by talking to
 * {@code CropRegistry}. CropsNH fills those maps from its own {@code postInit}, which runs before this addon registers
 * anything, so without this class the new crops would exist and grow but would be invisible and unusable in all four
 * machines.
 *
 * <p>
 * Why it does not just call CropsNH's own loaders again: each of them walks the entire registry, so calling
 * {@code SeedGeneratorFakeRecipeLoader.postInit()} a second time would add a duplicate recipe for every base mod crop.
 * The recipe bodies below are therefore the same logic restricted to {@link ExtraCrops}.
 */
public final class ExtraFakeRecipeLoader {

    private ExtraFakeRecipeLoader() {}

    /** Every crop this addon registers, in registration order. */
    private static List<ICropCard> ownCrops() {
        List<ICropCard> crops = new ArrayList<>();
        crops.add(ExtraCrops.Amethyst);
        crops.add(ExtraCrops.Topaz);
        crops.add(ExtraCrops.Opal);
        crops.add(ExtraCrops.Jade);
        crops.add(ExtraCrops.Amber);
        crops.add(ExtraCrops.BlueTopaz);
        crops.add(ExtraCrops.Grossular);
        crops.add(ExtraCrops.Borax);
        crops.add(ExtraCrops.Cryolite);
        crops.add(ExtraCrops.Spodumene);
        crops.add(ExtraCrops.Lepidolite);
        crops.add(ExtraCrops.Zeolite);
        crops.add(ExtraCrops.Talc);
        crops.add(ExtraCrops.Chrome);
        crops.add(ExtraCrops.Magnesium);
        crops.add(ExtraCrops.OxygenBerry);
        crops.add(ExtraCrops.HydrogenBerry);
        crops.add(ExtraCrops.ChlorineBerry);
        crops.add(ExtraCrops.NaturalGasBerry);
        crops.add(ExtraCrops.BenzeneBerry);
        crops.add(ExtraCrops.NitrogenBerry);
        crops.add(ExtraCrops.HeliumBerry);
        crops.add(ExtraCrops.ArgonBerry);
        crops.add(ExtraCrops.RadonBerry);
        crops.add(ExtraCrops.NeonBerry);
        crops.add(ExtraCrops.KryptonBerry);
        crops.add(ExtraCrops.XenonBerry);
        crops.add(ExtraCrops.OganessonBerry);
        return crops;
    }

    /**
     * True when the crop belongs to this addon.
     *
     * <p>
     * Crop ids take the form {@code modId:cropName}, so the namespace prefix is enough to tell this addon's mutations
     * apart from the base mod's in the shared {@code MutationRegistry}.
     */
    private static boolean isOwnCrop(ICropCard crop) {
        return crop != null && crop.getId() != null
            && crop.getId()
                .startsWith(ExtraReference.MOD_ID + ":");
    }

    public static void postInit() {
        seedGenerator();
        cropBreeder();
        cropGeneExtractor();
        cropSynthesizer();
    }

    // region seed generator

    private static void seedGenerator() {
        for (ICropCard cc : ownCrops()) {
            if (cc.hideFromNEI()) continue;

            ItemStack seedStack = cc.getSeedItem(SeedStats.DEFAULT_ANALYZED);
            // stackSize 0 turns the seed into a "type only" ingredient: the machine matches any stats.
            seedStack.stackSize = 0;
            seedStack.getTagCompound()
                .removeTag(Names.NBT.gain);
            seedStack.getTagCompound()
                .removeTag(Names.NBT.growth);
            seedStack.getTagCompound()
                .removeTag(Names.NBT.resistance);

            if (cc.getDuplicationCatalystsForNEI()
                .isEmpty()) {
                addDuplicationRecipe(cc, seedStack, null);
            } else {
                for (Object catalyst : cc.getDuplicationCatalystsForNEI()) {
                    addDuplicationRecipe(cc, seedStack, catalyst);
                }
            }
        }
    }

    private static void addDuplicationRecipe(ICropCard cc, ItemStack seed, Object catalyst) {
        // a negative crossing threshold means the crop is not crossbreedable, so it has no seed recipe either
        if (cc.getCrossingThreshold() < 0.0f) return;

        for (Object2FloatMap.Entry<Fluid> allowedFluid : MTESeedGenerator.ALLOWED_LIQUID_FERTILIZER
            .object2FloatEntrySet()) {
            GTRecipeBuilder recipe = GTValues.RA.stdBuilder()
                .duration(MTESeedGenerator.BASE_RECIPE_DURATION)
                .eut(MTESeedGenerator.BASE_RECIPE_EUT)
                .fluidInputs(
                    new FluidStack(
                        allowedFluid.getKey(),
                        MTESeedGenerator.getFluidAmount(
                            Constants.MAX_SEED_STAT,
                            Constants.MAX_SEED_STAT,
                            Constants.MAX_SEED_STAT,
                            allowedFluid.getFloatValue())))
                .itemOutputs(seed)
                .nbtSensitive()
                .ignoreCollision()
                .metadata(CropsNHGTRecipeMaps.CROPSNH_CROP_METADATAKEY, cc)
                .fake();

            if (catalyst instanceof Object[]) {
                Object[] cat = (Object[]) catalyst;
                // an ore dictionary catalyst needs the alternate input form, because the concrete stack is unknown
                if (OreDictionary.getOres((String) cat[0], false)
                    .isEmpty()) {
                    LogHelper.warn(
                        ExtraReference.MOD_NAME + ": skipping empty ore dict catalyst " + cat[0]
                            + " for crop "
                            + cc.getId());
                } else {
                    Optional<GTRecipe.GTRecipe_WithAlt> opt = recipe.itemInputs(seed, catalyst)
                        .forceOreDictInput()
                        .buildWithAlt();
                    if (opt.isPresent()) {
                        CropsNHGTRecipeMaps.fakeSeedGeneratorRecipes.add(opt.get());
                    } else {
                        LogHelper.warn(
                            ExtraReference.MOD_NAME + ": failed to build ore-dict seed recipe for " + cc.getId());
                    }
                }
                return;
            } else if (catalyst instanceof ItemStack) {
                recipe.itemInputs(seed, catalyst);
            } else if (catalyst != null) {
                LogHelper.warn(ExtraReference.MOD_NAME + ": unsupported seed catalyst for " + cc.getId());
                return;
            } else {
                recipe.itemInputs(seed);
            }
            recipe.addTo(CropsNHGTRecipeMaps.fakeSeedGeneratorRecipes);
        }
    }

    // endregion seed generator

    // region crop breeder

    private static void cropBreeder() {
        for (ICropMutation mutation : MutationRegistry.instance.getDeterministicMutations()) {
            // base mod mutations already have their recipes; only ours need building here
            if (!isOwnCrop(mutation.getOutput())) continue;
            if (mutation.getOutput()
                .hideFromNEI()) continue;

            List<Object> inputs = new ArrayList<>();
            for (ICropCard parent : mutation.getParents()) {
                ItemStack seedStack = parent.getSeedItem(SeedStats.DEFAULT_ANALYZED);
                seedStack.stackSize = 1;
                seedStack.getTagCompound()
                    .removeTag(Names.NBT.gain);
                seedStack.getTagCompound()
                    .removeTag(Names.NBT.growth);
                seedStack.getTagCompound()
                    .removeTag(Names.NBT.resistance);
                inputs.add(seedStack);
            }

            final int tier = mutation.getOutput()
                .getTier();

            GTRecipeBuilder template = GTValues.RA.stdBuilder()
                .metadata(CropsNHGTRecipeMaps.CROPSNH_CROP_MUTATION_METADATAKEY, mutation)
                .eut(mutation.getBreedingMachineRecipeEUt())
                .duration(mutation.getBreedingMachineRecipeDuration())
                .itemOutputs(
                    mutation.getOutput()
                        .getSeedItem(SeedStats.DEFAULT_ANALYZED))
                .nbtSensitive();

            List<List<ItemStack>> catalysts = mutation.getBreedingMachineCatalystsForNEI(true);
            if (catalysts != null && !catalysts.isEmpty()) {
                for (List<ItemStack> slot : catalysts) {
                    if (slot == null || slot.isEmpty()) continue;
                    inputs.add(slot.toArray(new ItemStack[0]));
                }
            }
            template.itemInputs(inputs.toArray());

            for (Object2FloatMap.Entry<Fluid> allowedFluid : MTECropBreeder.ALLOWED_LIQUID_FERTILIZER
                .object2FloatEntrySet()) {
                GTRecipeBuilder builder = template.copy()
                    .fluidInputs(
                        new FluidStack(
                            allowedFluid.getKey(),
                            MTECropBreeder.getFluidAmount(
                                tier,
                                Constants.MAX_SEED_STAT,
                                Constants.MAX_SEED_STAT,
                                Constants.MAX_SEED_STAT,
                                allowedFluid.getFloatValue())));

                if (catalysts == null || catalysts.isEmpty()) {
                    builder.addTo(CropsNHGTRecipeMaps.fakeCropBreederRecipeMap);
                } else {
                    Optional<GTRecipe.GTRecipe_WithAlt> opt = builder.forceOreDictInput()
                        .buildWithAlt();
                    if (opt.isPresent()) {
                        CropsNHGTRecipeMaps.fakeCropBreederRecipeMap.add(opt.get());
                    } else {
                        LogHelper.warn(
                            ExtraReference.MOD_NAME + ": failed to build mutation recipe for "
                                + mutation.getOutput()
                                    .getId());
                    }
                }
            }
        }
    }

    // endregion crop breeder

    // region gene extractor

    /**
     * The four circuits of the gene extractor, one per scan target.
     *
     * <p>
     * The lang keys are CropsNH's, not this addon's: the machine is the base mod's, and the orb names have to match what
     * the base mod's own NEI pages show.
     */
    private static final class CircuitResult {

        private final ItemStack orb;
        private final ItemStack circuit;
        private final int duration;

        private CircuitResult(int circuitNo) {
            String unlocalizedName;
            switch (circuitNo) {
                case 1:
                    unlocalizedName = ExtraReference.CROPSNH_MOD_ID + "_nei.cropGeneExtractor.tooltip.scanSpecimen";
                    break;
                case 2:
                    unlocalizedName = ExtraReference.CROPSNH_MOD_ID + "_nei.cropGeneExtractor.tooltip.scanGrowth";
                    break;
                case 3:
                    unlocalizedName = ExtraReference.CROPSNH_MOD_ID + "_nei.cropGeneExtractor.tooltip.scanGain";
                    break;
                default:
                    unlocalizedName = ExtraReference.CROPSNH_MOD_ID + "_nei.cropGeneExtractor.tooltip.scanResistance";
                    break;
            }
            this.orb = ItemList.Tool_DataOrb.getWithName(1L, StatCollector.translateToLocal(unlocalizedName));
            this.circuit = GTUtility.getIntegratedCircuit(circuitNo);
            this.duration = MTECropGeneExtractor.getRecipeDuration(circuitNo);
        }
    }

    private static void cropGeneExtractor() {
        CircuitResult[] cache = new CircuitResult[4];
        for (int circuitNo = 1; circuitNo <= 4; circuitNo++) {
            cache[circuitNo - 1] = new CircuitResult(circuitNo);
        }

        for (ICropCard cc : ownCrops()) {
            if (cc.hideFromNEI()) continue;
            ItemStack seedStack = cc.getSeedItem(SeedStats.DEFAULT_ANALYZED);

            GTRecipeBuilder template = GTValues.RA.stdBuilder()
                .eut(MTECropGeneExtractor.getRecipeEUt(cc))
                .metadata(CropsNHGTRecipeMaps.CROPSNH_CROP_METADATAKEY, cc)
                .special(ItemList.Tool_DataOrb.get(1L))
                .ignoreCollision()
                .fake();

            for (CircuitResult entry : cache) {
                template.copy()
                    .itemInputs(seedStack, entry.circuit)
                    .itemOutputs(entry.orb)
                    .duration(entry.duration)
                    .addTo(CropsNHGTRecipeMaps.fakeCropGeneExtractorRecipeMap);
            }
        }
    }

    // endregion gene extractor

    // region synthesizer

    private static void cropSynthesizer() {
        ItemStack growthOrb = ItemList.Tool_DataOrb.get(0L);
        BehaviourDataOrb.setDataTitle(growthOrb, Names.DataOrb.growth);
        ItemStack gainOrb = ItemList.Tool_DataOrb.get(0L);
        BehaviourDataOrb.setDataTitle(gainOrb, Names.DataOrb.gain);
        ItemStack resistanceOrb = ItemList.Tool_DataOrb.get(0L);
        BehaviourDataOrb.setDataTitle(resistanceOrb, Names.DataOrb.resistance);

        for (ICropCard cc : ownCrops()) {
            if (cc.hideFromNEI()) continue;

            // the specimen orb carries the crop id; CropsNH titles it with the resistance key, which looks like a copy
            // paste bug on their side but has to be mirrored or the machine will not recognise the orb.
            ItemStack specimenOrb = ItemList.Tool_DataOrb.get(0L);
            BehaviourDataOrb.setDataTitle(specimenOrb, Names.DataOrb.resistance);
            BehaviourDataOrb.setDataName(specimenOrb, cc.getId());

            int fluidAmount = MTECropSynthesizer
                .getFluidAmount(cc, Constants.MAX_SEED_STAT, Constants.MAX_SEED_STAT, Constants.MAX_SEED_STAT);

            GTValues.RA.stdBuilder()
                .metadata(CropsNHGTRecipeMaps.CROPSNH_CROP_METADATAKEY, cc)
                .itemInputs(specimenOrb, growthOrb, gainOrb, resistanceOrb)
                .fluidInputs(Materials.UUMatter.getFluid(fluidAmount))
                .itemOutputs(cc.getSeedItem(SeedStats.DEFAULT_ANALYZED))
                .eut(MTECropSynthesizer.getRecipeEUt(cc))
                .duration(MTECropSynthesizer.getRecipeDuration(cc))
                .fake()
                .ignoreCollision()
                .addTo(CropsNHGTRecipeMaps.fakeCropSynthesizerRecipeMap);
        }
    }

    // endregion synthesizer
}
