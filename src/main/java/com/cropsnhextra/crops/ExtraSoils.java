package com.cropsnhextra.crops;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.block.Block;

import com.gtnewhorizon.cropsnh.api.BlockWithMeta;
import com.gtnewhorizon.cropsnh.api.ISoilList;
import com.gtnewhorizon.cropsnh.farming.registries.SoilRegistry;
import com.gtnewhorizon.cropsnh.farming.registries.SoilTramplingResistanceRegistry;

import cpw.mods.fml.common.registry.GameRegistry;
import gregtech.api.GregTechAPI;
import gregtech.api.enums.MetaTileEntityIDs;

/**
 * Extra soil types added by this addon.
 *
 * <p>
 * GregTech's battery buffers (and ProjectRed's Battery Box, when present) are registered as crop soil so that crop
 * sticks can be placed on top of them and any crop can grow there. They are added to every base soil list rather than
 * to a list of their own because the base mod's crops, as well as this addon's, look up their soil through those shared
 * lists: a dedicated list would only be reachable by the handful of crops this addon controls.
 */
public final class ExtraSoils {

    /** Registry ids of every base soil list; compound lists are built from these and pick the addition up for free. */
    private static final String[] BASE_SOIL_TYPES = { "farmland", "sand", "soulsand", "dirtGrass", "mycelium", "end",
        "stone", "netherrack", "brick", "thaumLogs", "graveyard", "slimy", "gravel", "oilSands" };

    private ExtraSoils() {}

    public static void init() {
        List<BlockWithMeta> blocks = new ArrayList<>();

        // GregTech battery buffers, one meta per size and voltage tier.
        Block gtMachines = GregTechAPI.sBlockMachines;
        if (gtMachines != null) {
            for (MetaTileEntityIDs id : MetaTileEntityIDs.values()) {
                if (id.name()
                    .startsWith("BATTERY_BUFFER_")) {
                    blocks.add(new BlockWithMeta(gtMachines, id.ID));
                }
            }
        }

        // ProjectRed's Battery Box, the only block actually named "Battery Box" in the pack. Optional dependency.
        Block projRedMachines = GameRegistry.findBlock("ProjRed|Expansion", "machine2");
        if (projRedMachines != null) {
            blocks.add(new BlockWithMeta(projRedMachines, 5));
        }

        if (blocks.isEmpty()) return;

        BlockWithMeta[] soils = blocks.toArray(new BlockWithMeta[0]);
        for (String type : BASE_SOIL_TYPES) {
            ISoilList list = SoilRegistry.instance.get(type);
            list.registerBlock(soils);
        }
        // Metal casings should not be trampled.
        for (BlockWithMeta soil : soils) {
            SoilTramplingResistanceRegistry.instance.setResistance(soil, SoilTramplingResistanceRegistry.IMMUNE);
        }
    }
}
