package dev.uraneptus.chromatica_model_smithing.smith.blockstate;

import dev.uraneptus.chromatica_model_smithing.provider.block.ChromaticaBlockStateSystem;
import net.minecraft.world.level.block.Block;

import java.util.function.Consumer;
import java.util.function.Supplier;

public record ChromaticaBlockStateSystemData<T extends ChromaticaBlockStateSystem>(T provider, Consumer<Supplier<? extends Block>> consumer) {
}
