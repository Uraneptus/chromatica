package dev.uraneptus.chromatica_model_smithing.smith.blockstate;

import dev.uraneptus.chromatica_model_smithing.smith.ChromaticaItemModelSmithTypes;
import dev.uraneptus.chromatica_model_smithing.provider.block.ChromaticaBlockStateSystem;
import dev.uraneptus.chromatica_model_smithing.smith.itemmodel.ChromaticaItemModelSmith;
import net.minecraft.world.level.block.Block;

import java.util.Collection;
import java.util.List;
import java.util.function.Supplier;

@SuppressWarnings("unused")
public class ChromaticaBlockStateSmith<T extends Block> extends ChromaticaAbstractBlockStateSmith<T> {

    protected final SmithStateSupplier<T> stateSupplier;
    protected final ChromaticaItemModelSmith defaultItemModelSmith;

    public ChromaticaBlockStateSmith(Class<T> blockClass, SmithStateSupplier<T> stateSupplier) {
        this(blockClass, ChromaticaItemModelSmithTypes.BLOCK_MODEL_ITEM, stateSupplier);
    }

    public ChromaticaBlockStateSmith(Class<T> blockClass, ChromaticaItemModelSmith defaultItemModelSmith, SmithStateSupplier<T> stateSupplier) {
        super(blockClass);
        this.stateSupplier = stateSupplier;
        this.defaultItemModelSmith = defaultItemModelSmith;
    }

    @SafeVarargs
    public final void act(ChromaticaBlockStateSystemData<?> data, Supplier<? extends Block>... blocks) {
        act(data, List.of(blocks));
    }

    @SafeVarargs
    public final void act(ChromaticaBlockStateSystemData<?> data, ChromaticaItemModelSmith smith, Supplier<? extends Block>... blocks) {
        act(data, smith, List.of(blocks));
    }

    public void act(ChromaticaBlockStateSystemData<?> data, Collection<Supplier<? extends Block>> blocks) {
        act(data, defaultItemModelSmith, blocks);
    }

    public void act(ChromaticaBlockStateSystemData<?> data, ChromaticaItemModelSmith smith, Collection<Supplier<? extends Block>> blocks) {
        for (Supplier<? extends Block> block : blocks) {
            tryAct(data, smith, block, stateSupplier::act);
        }
    }

    public interface SmithStateSupplier<T extends Block> {
        void act(T block, ChromaticaBlockStateSystem provider);
    }
}