package net.mindoth.spellmaker.registries;

import net.mindoth.spellmaker.SpellMaker;
import net.mindoth.spellmaker.block.AlembicBlock;
import net.mindoth.spellmaker.block.CalcinatorBlock;
import net.mindoth.spellmaker.block.SpellMakingTableBlock;
import net.mindoth.spellmaker.block.entity.AlembicBlockEntity;
import net.mindoth.spellmaker.block.entity.CalcinatorBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.TransparentBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;

public class ModBlocks {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(SpellMaker.MOD_ID);


    public static final DeferredBlock<Block> SPELL_MAKING_TABLE = registerBlock("spell_making_table",
            (properties) -> new SpellMakingTableBlock(properties.instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops().strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> CALCINATOR = registerBlock("calcinator",
            (properties) -> new CalcinatorBlock(properties.instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops().strength(3.5F).lightLevel(litBlockEmission(13))
            ));

    public static final DeferredBlock<Block> ALEMBIC = registerBlock("alembic",
            (properties) -> new AlembicBlock(properties.instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops().strength(3.5F).lightLevel(litBlockEmission(13))
            ));

    public static final DeferredBlock<Block> ARCANE_GLASS = registerBlock("arcane_glass",
            (properties) -> new TransparentBlock(properties.instrument(NoteBlockInstrument.HAT).strength(0.3F).sound(SoundType.GLASS)
                    .noOcclusion().isValidSpawn(Blocks::never).isRedstoneConductor(ModBlocks::never).isSuffocating(ModBlocks::never).isViewBlocking(ModBlocks::never)
            ));


    private static ToIntFunction<BlockState> litBlockEmission(int pLightValue) {
        return p_50763_ -> p_50763_.getValue(BlockStateProperties.LIT) ? pLightValue : 0;
    }

    public static boolean never(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos) {
        return false;
    }


    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.registerItem(name, (properties) -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));
    }

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, SpellMaker.MOD_ID);

    public static final Supplier<BlockEntityType<CalcinatorBlockEntity>> CALCINATOR_BLOCK_ENTITY =
            BLOCK_ENTITIES.register("calcinator_block_entity", () -> new BlockEntityType<>(CalcinatorBlockEntity::new, ModBlocks.CALCINATOR.get()));

    public static final Supplier<BlockEntityType<AlembicBlockEntity>> ALEMBIC_BLOCK_ENTITY =
            BLOCK_ENTITIES.register("alembic_block_entity", () -> new BlockEntityType<>(AlembicBlockEntity::new, ModBlocks.ALEMBIC.get()));
}
