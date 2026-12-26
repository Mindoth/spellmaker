package net.mindoth.spellmaker;

import com.mojang.blaze3d.platform.InputConstants;
import net.mindoth.spellmaker.client.gui.screen.AlembicScreen;
import net.mindoth.spellmaker.client.gui.screen.CalcinatorScreen;
import net.mindoth.spellmaker.client.gui.screen.HudMana;
import net.mindoth.spellmaker.client.gui.screen.SpellMakingScreen;
import net.mindoth.spellmaker.client.model.ArcaneRobeModel;
import net.mindoth.spellmaker.client.model.ForestRobeModel;
import net.mindoth.spellmaker.client.model.WoolRobeModel;
import net.mindoth.spellmaker.config.ModClientConfig;
import net.mindoth.spellmaker.entity.ProjectileSpellMultiRenderer;
import net.mindoth.spellmaker.entity.ProjectileSpellSingleRenderer;
import net.mindoth.spellmaker.item.ModDyeableItem;
import net.mindoth.spellmaker.item.weapon.SpellBookItem;
import net.mindoth.spellmaker.network.AskToOpenSpellBookPacket;
import net.mindoth.spellmaker.registries.ModBlocks;
import net.mindoth.spellmaker.registries.ModEntities;
import net.mindoth.spellmaker.registries.ModItems;
import net.mindoth.spellmaker.registries.ModMenus;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DyedItemColor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
import net.neoforged.neoforge.network.PacketDistributor;
import org.lwjgl.glfw.GLFW;

public class SpellMakerClient {

    public static void registerHandlers(IEventBus modBus, ModContainer modContainer) {
        modBus.addListener(SpellMakerClient::clientSetup);
        modBus.addListener(SpellMakerClient::registerEntityRenderers);
        modBus.addListener(SpellMakerClient::registerLayerDefinitions);
        modBus.addListener(SpellMakerClient::registerItemColors);
        modContainer.registerConfig(ModConfig.Type.CLIENT, ModClientConfig.SPEC);
    }

    @SuppressWarnings("deprecation")
    public static void clientSetup(FMLClientSetupEvent event) {
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.ARCANE_GLASS.get(), RenderType.translucent());
    }

    public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
        for ( ResourceLocation id : ModItems.ITEMS.getRegistry().get().keySet() ) {
            Item item = BuiltInRegistries.ITEM.get(id);
            if ( item instanceof ModDyeableItem modItem ) {
                event.register((stack, layer) -> layer > 0 ? -1 : DyedItemColor.getOrDefault(stack, modItem.getDefaultColor()), item);
            }
        }
    }

    private static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.SPELL_PROJECTILE_SINGLE.get(), ProjectileSpellSingleRenderer::new);
        event.registerEntityRenderer(ModEntities.SPELL_PROJECTILE_MULTI.get(), ProjectileSpellMultiRenderer::new);
    }

    public static final ModelLayerLocation WOOL_ROBE = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(SpellMaker.MOD_ID, "main"), "wool_robe");
    public static final ModelLayerLocation ARCANE_ROBE = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(SpellMaker.MOD_ID, "main"), "arcane_robe");
    public static final ModelLayerLocation FOREST_ROBE = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(SpellMaker.MOD_ID, "main"), "forest_robe");

    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(WOOL_ROBE, () -> WoolRobeModel.createBodyLayer(true));
        event.registerLayerDefinition(WOOL_ROBE, () -> WoolRobeModel.createBodyLayer(false));
        event.registerLayerDefinition(ARCANE_ROBE, () -> ArcaneRobeModel.createBodyLayer(true));
        event.registerLayerDefinition(ARCANE_ROBE, () -> ArcaneRobeModel.createBodyLayer(false));
        event.registerLayerDefinition(FOREST_ROBE, () -> ForestRobeModel.createBodyLayer());
    }

    @EventBusSubscriber(modid = SpellMaker.MOD_ID, value = Dist.CLIENT)
    public static class ClientForgeEvents {

        @SubscribeEvent
        public static void onKeyInput(InputEvent.Key event) {
            Minecraft mc = Minecraft.getInstance();
            if ( mc.level == null ) return;
            onInput(mc, event.getKey(), event.getAction());
        }

        private static void onInput(Minecraft instance, int key, int keyAction) {
            Player player = instance.player;
            if ( player == null ) return;
            if ( instance.screen == null ) {
                if ( key == OPEN_SPELL_BOOK.getKey().getValue() ) {
                    if ( keyAction == 1 && !SpellBookItem.getSpellBookSlot(player).isEmpty() ) {
                        if ( SpellBookItem.getTaggedSpellBookSlot(player).isEmpty() ) {
                            ItemStack book = SpellBookItem.getSpellBookSlot(player);
                            SpellBookItem.handleSignature(player, book);
                            PacketDistributor.sendToServer(new AskToOpenSpellBookPacket(book));
                        }
                        else PacketDistributor.sendToServer(new AskToOpenSpellBookPacket(SpellBookItem.getTaggedSpellBookSlot(player)));
                    }
                }
            }
        }
    }

    public static final String KEY_OPEN_SPELL_BOOK = "key.spellmaker.open_spell_book";
    public static final String KEY_CATEGORY_SPELLMAKER = "key.category.spellmaker";
    public static final KeyMapping OPEN_SPELL_BOOK = new KeyMapping(KEY_OPEN_SPELL_BOOK, KeyConflictContext.IN_GAME, InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_B, KEY_CATEGORY_SPELLMAKER);

    @SuppressWarnings("removal")
    @EventBusSubscriber(modid = SpellMaker.MOD_ID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
    public static class ClientModBusEvents {

        @SubscribeEvent
        public static void onKeyRegister(RegisterKeyMappingsEvent event) {
            event.register(OPEN_SPELL_BOOK);
        }

        @SubscribeEvent
        public static void onRegisterOverlays(RegisterGuiLayersEvent event) {
            event.registerBelow(VanillaGuiLayers.AIR_LEVEL, ResourceLocation.fromNamespaceAndPath(SpellMaker.MOD_ID, "mana_hud"), HudMana.OVERLAY);
        }

        @SubscribeEvent
        public static void registerScreens(RegisterMenuScreensEvent event) {
            event.register(ModMenus.SPELL_MAKING_MENU.get(), SpellMakingScreen::new);
            event.register(ModMenus.CALCINATOR_MENU.get(), CalcinatorScreen::new);
            event.register(ModMenus.ALEMBIC_MENU.get(), AlembicScreen::new);
        }
    }
}
