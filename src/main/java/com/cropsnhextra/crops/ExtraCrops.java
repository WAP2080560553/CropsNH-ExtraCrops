package com.cropsnhextra.crops;

import java.util.ArrayList;
import java.util.List;

import com.cropsnhextra.crops.berries.CropArgonBerry;
import com.cropsnhextra.crops.berries.CropBenzeneBerry;
import com.cropsnhextra.crops.berries.CropChlorineBerry;
import com.cropsnhextra.crops.berries.CropHeliumBerry;
import com.cropsnhextra.crops.berries.CropHydrogenBerry;
import com.cropsnhextra.crops.berries.CropKryptonBerry;
import com.cropsnhextra.crops.berries.CropNaturalGasBerry;
import com.cropsnhextra.crops.berries.CropNeonBerry;
import com.cropsnhextra.crops.berries.CropNitrogenBerry;
import com.cropsnhextra.crops.berries.CropOganessonBerry;
import com.cropsnhextra.crops.berries.CropOxygenBerry;
import com.cropsnhextra.crops.berries.CropRadonBerry;
import com.cropsnhextra.crops.berries.CropXenonBerry;

/**
 * Holds one instance of every crop this addon registers.
 *
 * <p>
 * CropsNH exposes its own crops through {@code CropsNHCrops}, a class of public static fields that the mutation loader
 * reads when it wires up breeding chains. This addon needs the same thing for the same reason: mutations reference crop
 * instances directly, so they have to be reachable after registration rather than rebuilt from an id.
 *
 * <p>
 * The fields are deliberately non-final: they are assigned by {@link ExtraCropLoader} during {@code postInit}, and
 * anything that reads them before that point would see null. Nothing outside the loader and the mutation loader should
 * touch them.
 *
 * <p>
 * The addon only ships the thirteen gas berries. An earlier version also registered seven gem crops, six industrial
 * minerals and two metals, all of which grew on stone with a sub-soil requirement; those were removed because the gas
 * berries are the reason the addon exists and everything else was one more unreachable chain to maintain. Because the
 * berries derive from the base mod's oil berry, they need no sub-soil of their own: {@code CropsNHSoilTypes.oil} comes
 * straight from CropsNH.
 */
public final class ExtraCrops {

    private ExtraCrops() {}

    // gas berries, mirroring the base mod's oil berry
    public static ExtraCropCard OxygenBerry;
    public static ExtraCropCard HydrogenBerry;
    public static ExtraCropCard ChlorineBerry;
    public static ExtraCropCard NaturalGasBerry;
    public static ExtraCropCard BenzeneBerry;
    public static ExtraCropCard NitrogenBerry;
    public static ExtraCropCard HeliumBerry;
    public static ExtraCropCard ArgonBerry;
    public static ExtraCropCard RadonBerry;
    public static ExtraCropCard NeonBerry;
    public static ExtraCropCard KryptonBerry;
    public static ExtraCropCard XenonBerry;
    public static ExtraCropCard OganessonBerry;

    /**
     * Instantiates every crop above.
     *
     * <p>
     * Only constructs them; registration is {@link ExtraCropLoader}'s job. Splitting the two keeps the mutation loader
     * able to reference {@code ExtraCrops.X} regardless of registration order.
     */
    public static void init() {
        OxygenBerry = new CropOxygenBerry();
        HydrogenBerry = new CropHydrogenBerry();
        ChlorineBerry = new CropChlorineBerry();
        NaturalGasBerry = new CropNaturalGasBerry();
        BenzeneBerry = new CropBenzeneBerry();
        NitrogenBerry = new CropNitrogenBerry();
        HeliumBerry = new CropHeliumBerry();
        ArgonBerry = new CropArgonBerry();
        RadonBerry = new CropRadonBerry();
        NeonBerry = new CropNeonBerry();
        KryptonBerry = new CropKryptonBerry();
        XenonBerry = new CropXenonBerry();
        OganessonBerry = new CropOganessonBerry();
    }

    /**
     * Every crop, in registration order.
     *
     * <p>
     * Registration, the mutation loader and the fake recipe loader all need the full list, and keeping three
     * hand-maintained copies of it means every new crop is a chance to add it to two of them and forget the third. The
     * symptom of forgetting here is silent: the crop still exists, it just never shows up in the crop machines.
     */
    public static List<ExtraCropCard> all() {
        List<ExtraCropCard> crops = new ArrayList<>();
        crops.add(OxygenBerry);
        crops.add(HydrogenBerry);
        crops.add(ChlorineBerry);
        crops.add(NaturalGasBerry);
        crops.add(BenzeneBerry);
        crops.add(NitrogenBerry);
        crops.add(HeliumBerry);
        crops.add(ArgonBerry);
        crops.add(RadonBerry);
        crops.add(NeonBerry);
        crops.add(KryptonBerry);
        crops.add(XenonBerry);
        crops.add(OganessonBerry);
        return crops;
    }
}
