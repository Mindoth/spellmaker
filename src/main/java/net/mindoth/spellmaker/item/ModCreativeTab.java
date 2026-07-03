package net.mindoth.spellmaker.item;

import net.mindoth.spellmaker.SpellMaker;
import net.mindoth.spellmaker.registries.ModBlocks;
import net.mindoth.spellmaker.registries.ModItems;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeTab {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SpellMaker.MOD_ID);

    public static final Supplier<CreativeModeTab> SPELL_MAKER_TAB = CREATIVE_MODE_TABS.register("spellmaker_tab", () ->
            CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.PARCHMENT.get())).title(Component.translatable("itemGroup.spellmaker_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        for ( DeferredHolder<Block, ? extends Block> block : ModBlocks.BLOCKS.getEntries() ) output.accept(block.get());
                        for ( DeferredHolder<Item, ? extends Item> item : ModItems.ITEMS.getEntries() ) {
                            if ( item.get() instanceof ArcanePotionItem potion && potion.components().has(DataComponents.POTION_CONTENTS)
                                    && potion.components().get(DataComponents.POTION_CONTENTS) == PotionContents.EMPTY ) {
                                continue;
                            }
                            output.accept(item.get());
                        }
                    }).build());
}
