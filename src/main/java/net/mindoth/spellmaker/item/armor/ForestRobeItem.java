package net.mindoth.spellmaker.item.armor;

import net.mindoth.spellmaker.SpellMakerClient;
import net.mindoth.spellmaker.client.model.ForestRobeModel;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ArmorMaterial;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

public class ForestRobeItem extends ColorableArmorItem {

    public ForestRobeItem(Holder<ArmorMaterial> pMaterial, Type pType, Properties pProperties, int defaultColor, AttributeContainer... attributes) {
        super(pMaterial, pType, pProperties, defaultColor, attributes);
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public HumanoidModel<?> provideArmorModelForSlot() {
        return new ForestRobeModel(Minecraft.getInstance().getEntityModels().bakeLayer(SpellMakerClient.FOREST_ROBE));
    }
}
