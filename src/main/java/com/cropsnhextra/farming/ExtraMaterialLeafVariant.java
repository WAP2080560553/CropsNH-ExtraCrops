package com.cropsnhextra.farming;

import com.cropsnhextra.reference.ExtraReference;
import com.gtnewhorizon.cropsnh.farming.materialleaf.MaterialLeafVariant;

/**
 * A material leaf variant whose icon lives in this addon's assets instead of CropsNH's.
 *
 * <p>
 * {@link MaterialLeafVariant} hard codes {@code Reference.MOD_ID + ":materialLeaf/" + name} as the icon path, so a
 * plain instance would ask the atlas for {@code cropsnh:materialLeaf/oxygenBerry} and get the missing texture. The
 * {@code iconName} field is protected, so the fix is to overwrite it after the super constructor has run; everything
 * else (the item, the meta value, the unlocalised name, the tooltip hook) stays exactly as the base mod implements it.
 *
 * <p>
 * The unlocalised name is deliberately left in the base mod's namespace, because the item itself is
 * {@code cropsnh:materialLeaf} and it would be misleading for the same item stack to report two different namespaces
 * depending on who registered the meta value. The lang key it produces,
 * {@code item.cropsnh:materialLeaf.<name>.name}, is a global translation key, so this addon's lang file can supply the
 * English text even though the namespace belongs to CropsNH.
 */
public class ExtraMaterialLeafVariant extends MaterialLeafVariant {

    public ExtraMaterialLeafVariant(int id, String unlocalizedName, String materialType) {
        super(id, unlocalizedName, materialType);
        this.iconName = ExtraReference.MOD_ID + ":materialLeaf/" + unlocalizedName;
    }
}
