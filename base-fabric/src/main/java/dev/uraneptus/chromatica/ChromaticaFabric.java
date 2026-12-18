package dev.uraneptus.chromatica;

import net.fabricmc.api.ModInitializer;

public class ChromaticaFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        ChromaticaCore.init();
    }
}
