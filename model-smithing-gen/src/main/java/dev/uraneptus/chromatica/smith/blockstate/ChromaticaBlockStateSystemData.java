package dev.uraneptus.chromatica.smith.blockstate;

import dev.uraneptus.chromatica.provider.block.ChromaticaBlockStateSystem;
import net.minecraft.world.level.block.Block;

import java.util.function.Consumer;
import java.util.function.Supplier;

public record ChromaticaBlockStateSystemData<T extends ChromaticaBlockStateSystem>(T provider, Consumer<Supplier<? extends Block>> consumer) {
}
