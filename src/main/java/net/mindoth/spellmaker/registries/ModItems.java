package net.mindoth.spellmaker.registries;

import net.mindoth.spellmaker.SpellMaker;
import net.mindoth.spellmaker.item.*;
import net.mindoth.spellmaker.item.armor.*;
import net.mindoth.spellmaker.item.sigil.*;
import net.mindoth.spellmaker.item.weapon.ModToolTiers;
import net.mindoth.spellmaker.item.tool.SickleItem;
import net.mindoth.spellmaker.item.weapon.ColorableSpellBookItem;
import net.mindoth.spellmaker.item.weapon.ColorableStaffItem;
import net.mindoth.spellmaker.util.SpellColor;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SpellMaker.MOD_ID);

    //Materials
    public static final DeferredItem<Item> PLANT_FIBER = ITEMS.register("plant_fiber",
            () -> new Item(new Item.Properties()));


    public static final DeferredItem<Item> WOOD_ASH = ITEMS.register("wood_ash",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> ALCHEMICAL_ASH = ITEMS.register("alchemical_ash",
            () -> new Item(new Item.Properties()));


    public static final DeferredItem<Item> BASIC_SIGIL_ESSENCE = ITEMS.register("basic_sigil_essence",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> REFINED_SIGIL_ESSENCE = ITEMS.register("refined_sigil_essence",
            () -> new Item(new Item.Properties()));


    public static final DeferredItem<Item> DESTRUCTION_DUST = ITEMS.register("destruction_dust",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> ALTERATION_DUST = ITEMS.register("alteration_dust",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> RESTORATION_DUST = ITEMS.register("restoration_dust",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> CONJURATION_DUST = ITEMS.register("conjuration_dust",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> ILLUSION_DUST = ITEMS.register("illusion_dust",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> ARCANE_DUST = ITEMS.register("arcane_dust",
            () -> new Item(new Item.Properties()));


    public static final DeferredItem<Item> ARCANE_GEM = ITEMS.register("arcane_gem",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> ARCANE_INGOT = ITEMS.register("arcanum_ingot",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> MANA_ESSENCE = ITEMS.register("mana_essence",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> SOUL_OF_THE_FOREST = ITEMS.register("soul_of_the_forest",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> LIVING_ESSENCE = ITEMS.register("living_essence",
            () -> new Item(new Item.Properties()));


    public static final DeferredItem<Item> PARCHMENT = ITEMS.register("parchment",
            () -> new ParchmentItem(new Item.Properties(), 3));


    public static final DeferredItem<Item> WOOL_CLOTH = ITEMS.register("wool_cloth",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> ARCANE_CLOTH = ITEMS.register("arcane_cloth",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> FOREST_CLOTH = ITEMS.register("forest_cloth",
            () -> new Item(new Item.Properties()));

    //Consumables
    public static final DeferredItem<Item> GOLDEN_BREAD = ITEMS.register("golden_bread",
            () -> new Item(new Item.Properties().food(ModFood.GOLDEN_BREAD)));

    //Equipment
    public static final DeferredItem<Item> SICKLE = ITEMS.register("sickle",
            () -> new SickleItem(new Item.Properties().durability(238)));

    public static final DeferredItem<Item> ARCANUM_SWORD = ITEMS.register("arcanum_sword",
            () -> new SwordItem(ModToolTiers.ARCANUM, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolTiers.ARCANUM, 3.0F, -2.4F))));

    public static final DeferredItem<Item> ARCANUM_PICKAXE = ITEMS.register("arcanum_pickaxe",
            () -> new PickaxeItem(ModToolTiers.ARCANUM, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolTiers.ARCANUM, 1.0F, -2.8F))));

    public static final DeferredItem<Item> ARCANUM_SHOVEL = ITEMS.register("arcanum_shovel",
            () -> new ShovelItem(ModToolTiers.ARCANUM, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(ModToolTiers.ARCANUM, 1.5F, -3.0F))));

    public static final DeferredItem<Item> ARCANUM_AXE = ITEMS.register("arcanum_axe",
            () -> new AxeItem(ModToolTiers.ARCANUM, new Item.Properties()
                    .attributes(AxeItem.createAttributes(ModToolTiers.ARCANUM, 6.0F, -3.2F))));

    public static final DeferredItem<Item> ARCANUM_HOE = ITEMS.register("arcanum_hoe",
            () -> new HoeItem(ModToolTiers.ARCANUM, new Item.Properties()
                    .attributes(HoeItem.createAttributes(ModToolTiers.ARCANUM, -2.0F, 0.0F))));


    public static final DeferredItem<Item> ARCANUM_HELMET = ITEMS.register("arcanum_helmet",
            () -> new MagickArmorItem(ModArmorMaterials.ARCANUM_MATERIAL, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(15)),
                    MagickItem.withMagickAttributes(15, 0, 0, 0)));

    public static final DeferredItem<Item> ARCANUM_CHESTPLATE = ITEMS.register("arcanum_chestplate",
            () -> new MagickArmorItem(ModArmorMaterials.ARCANUM_MATERIAL, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(15)),
                    MagickItem.withMagickAttributes(40, 0, 0, 0)));

    public static final DeferredItem<Item> ARCANUM_LEGGINGS = ITEMS.register("arcanum_leggings",
            () -> new MagickArmorItem(ModArmorMaterials.ARCANUM_MATERIAL, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(15)),
                    MagickItem.withMagickAttributes(30, 0, 0, 0)));

    public static final DeferredItem<Item> ARCANUM_BOOTS = ITEMS.register("arcanum_boots",
            () -> new MagickArmorItem(ModArmorMaterials.ARCANUM_MATERIAL, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(15)),
                    MagickItem.withMagickAttributes(15, 0, 0, 0)));


    public static final DeferredItem<Item> SPELL_BOOK = ITEMS.register("spell_book",
            () -> new ColorableSpellBookItem(new Item.Properties(),
                    ModDyeableItem.BLUE));

    public static final DeferredItem<Item> WOODEN_STAFF = ITEMS.register("wooden_staff",
            () -> new ColorableStaffItem(new Item.Properties().durability(128), 0, 0,
                    ModDyeableItem.GRAY));

    public static final DeferredItem<Item> GOLDEN_STAFF = ITEMS.register("golden_staff",
            () -> new ColorableStaffItem(new Item.Properties().durability(512), 0, 0,
                    ModDyeableItem.GRAY, MagickItem.withMagickAttributes(0, 0, 0.05D, 0)));

    public static final DeferredItem<Item> NETHERITE_STAFF = ITEMS.register("netherite_staff",
            () -> new ColorableStaffItem(new Item.Properties().durability(1024), 0, 0,
                    ModDyeableItem.GRAY, MagickItem.withMagickAttributes(0, 0, 0.1D, 0)));


    public static final DeferredItem<Item> WOOL_ROBE_HOOD = ITEMS.register("wool_robe_hood",
            () -> new WoolRobeItem(ModArmorMaterials.WOOL_ROBE, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(5)),
                    ModDyeableItem.GRAY, MagickItem.withMagickAttributes(15, 1, 0, 0)));

    public static final DeferredItem<Item> WOOL_ROBE_HAT = ITEMS.register("wool_robe_hat",
            () -> new WoolRobeItem(ModArmorMaterials.WOOL_ROBE, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(5)),
                    ModDyeableItem.GRAY, MagickItem.withMagickAttributes(15, 1, 0, 0)));

    public static final DeferredItem<Item> WOOL_ROBE_TOP = ITEMS.register("wool_robe_top",
            () -> new WoolRobeItem(ModArmorMaterials.WOOL_ROBE, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(5)),
                    ModDyeableItem.GRAY, MagickItem.withMagickAttributes(40, 1, 0, 0)));

    public static final DeferredItem<Item> WOOL_ROBE_BOTTOM = ITEMS.register("wool_robe_bottom",
            () -> new WoolRobeItem(ModArmorMaterials.WOOL_ROBE, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(5)),
                    ModDyeableItem.GRAY, MagickItem.withMagickAttributes(30, 1, 0, 0)));

    public static final DeferredItem<Item> WOOL_ROBE_BOOTS = ITEMS.register("wool_robe_boots",
            () -> new WoolRobeItem(ModArmorMaterials.WOOL_ROBE, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(5)),
                    ModDyeableItem.GRAY, MagickItem.withMagickAttributes(15, 1, 0, 0)));

    public static final DeferredItem<Item> ARCANE_ROBE_HOOD = ITEMS.register("arcane_robe_hood",
            () -> new ArcaneRobeItem(ModArmorMaterials.ARCANE_ROBE, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(6)),
                    ModDyeableItem.BLUE, MagickItem.withMagickAttributes(30, 1, 0.05D, 0)));

    public static final DeferredItem<Item> ARCANE_ROBE_HAT = ITEMS.register("arcane_robe_hat",
            () -> new ArcaneRobeItem(ModArmorMaterials.ARCANE_ROBE, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(6)),
                    ModDyeableItem.BLUE, MagickItem.withMagickAttributes(30, 1, 0.05D, 0)));

    public static final DeferredItem<Item> ARCANE_ROBE_TOP = ITEMS.register("arcane_robe_top",
            () -> new ArcaneRobeItem(ModArmorMaterials.ARCANE_ROBE, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(6)),
                    ModDyeableItem.BLUE, MagickItem.withMagickAttributes(80, 1, 0.05D, 0)));

    public static final DeferredItem<Item> ARCANE_ROBE_BOTTOM = ITEMS.register("arcane_robe_bottom",
            () -> new ArcaneRobeItem(ModArmorMaterials.ARCANE_ROBE, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(6)),
                    ModDyeableItem.BLUE, MagickItem.withMagickAttributes(60, 1, 0.05D, 0)));

    public static final DeferredItem<Item> ARCANE_ROBE_BOOTS = ITEMS.register("arcane_robe_boots",
            () -> new ArcaneRobeItem(ModArmorMaterials.ARCANE_ROBE, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(6)),
                    ModDyeableItem.BLUE, MagickItem.withMagickAttributes(30, 1, 0.05D, 0)));

    public static final DeferredItem<Item> FOREST_ROBE_HOOD = ITEMS.register("forest_robe_hood",
            () -> new ForestRobeItem(ModArmorMaterials.FOREST_ROBE, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(6)),
                    ModDyeableItem.DARK_BROWN, MagickItem.withMagickAttributes(30, 2, 0, 0.5D)));

    public static final DeferredItem<Item> FOREST_ROBE_TOP = ITEMS.register("forest_robe_top",
            () -> new ForestRobeItem(ModArmorMaterials.FOREST_ROBE, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(6)),
                    ModDyeableItem.DARK_BROWN, MagickItem.withMagickAttributes(80, 2, 0, 0.5D)));

    public static final DeferredItem<Item> FOREST_ROBE_BOTTOM = ITEMS.register("forest_robe_bottom",
            () -> new ForestRobeItem(ModArmorMaterials.FOREST_ROBE, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(6)),
                    ModDyeableItem.DARK_BROWN, MagickItem.withMagickAttributes(60, 2, 0, 0.5D)));

    public static final DeferredItem<Item> FOREST_ROBE_BOOTS = ITEMS.register("forest_robe_boots",
            () -> new ForestRobeItem(ModArmorMaterials.FOREST_ROBE, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(6)),
                    ModDyeableItem.DARK_BROWN, MagickItem.withMagickAttributes(30, 2, 0, 0.5D)));

    //Sigils

    //Destruction
    public static final DeferredItem<Item> FIRE_SIGIL = ITEMS.register("fire_sigil",
            () -> new FireSigilItem(new Item.Properties(), SpellColor.FIRE,
                    0, 0, 64, 2, 0, 64, 1));

    public static final DeferredItem<Item> FROST_SIGIL = ITEMS.register("frost_sigil",
            () -> new FrostSigilItem(new Item.Properties(), SpellColor.FROST,
                    0, 0, 64, 2, 0, 64, 1));

    public static final DeferredItem<Item> SHOCK_SIGIL = ITEMS.register("shock_sigil",
            () -> new ShockSigilItem(new Item.Properties(), SpellColor.LIGHTNING,
                    0, 0, 64, 2, 0, 64, 4));

    //Alteration
    public static final DeferredItem<Item> SHEEP_FORM_SIGIL = ITEMS.register("sheep_form_sigil",
            () -> new SheepFormSigilItem(new Item.Properties(), SpellColor.ARCANE,
                    0, 0, 0, 0, 0, 64, 1,
                    ResourceLocation.parse("84527dc5-d3e5-4550-98ed-c8186c5d3089"), EntityType.SHEEP));

    public static final DeferredItem<Item> FISH_FORM_SIGIL = ITEMS.register("fish_form_sigil",
            () -> new FishFormSigilItem(new Item.Properties(), SpellColor.ARCANE,
                    0, 0, 0, 0, 0, 64, 1,
                    ResourceLocation.parse("b2bc1fd5-a121-42cf-b7cb-d29c61e3211c"), EntityType.COD));

    public static final DeferredItem<Item> CHICKEN_FORM_SIGIL = ITEMS.register("chicken_form_sigil",
            () -> new ChickenFormSigilItem(new Item.Properties(), SpellColor.ARCANE,
                    0, 0, 0, 0, 0, 64, 1,
                    ResourceLocation.parse("baa27f16-774d-4767-99e0-218112d9241f"), EntityType.CHICKEN));

    public static final DeferredItem<Item> WOLF_FORM_SIGIL = ITEMS.register("wolf_form_sigil",
            () -> new WolfFormSigilItem(new Item.Properties(), SpellColor.ARCANE,
                    0, 0, 0, 0, 0, 64, 1,
                    ResourceLocation.parse("78b10eca-0e4c-4f77-9ce1-e8f736fb8d0a"), EntityType.WOLF));

    //Restoration
    public static final DeferredItem<Item> GROWTH_SIGIL = ITEMS.register("growth_sigil",
            () -> new GrowthSigilItem(new Item.Properties(), SpellColor.NATURE,
                    15, 0, 0, 0, 0, 0, 0));

    public static final DeferredItem<Item> HEALING_SIGIL = ITEMS.register("healing_sigil",
            () -> new HealingSigilItem(new Item.Properties(), SpellColor.NATURE,
                    0, 0, 64, 8, 0, 0, 0));

    //Illusion
    public static final DeferredItem<Item> SLEEP_SIGIL = ITEMS.register("sleep_sigil",
            () -> new SleepSigilItem(new Item.Properties(), SpellColor.ARCANE,
                    0, 0, 0, 0, 0, 64, 1));


    //Arcane
    public static final DeferredItem<Item> EXCAVATION_SIGIL = ITEMS.register("excavation_sigil",
            () -> new ExcavationSigilItem(new Item.Properties(), SpellColor.NATURE,
                    0, 0, 4, 5, 0, 0, 0));

    public static final DeferredItem<Item> FORCE_SIGIL = ITEMS.register("force_sigil",
            () -> new ForceSigilItem(new Item.Properties(), SpellColor.ARCANE,
                    0, -10, 10, 10, 0, 0, 0));

    public static final DeferredItem<Item> DISPEL_SIGIL = ITEMS.register("dispel_sigil",
            () -> new DispelSigilItem(new Item.Properties(), SpellColor.ARCANE,
                    0, 0, 64, 40, 0, 0, 0));
}
