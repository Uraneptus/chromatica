package dev.uraneptus.chromatica;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(ChromaticaCore.ID)
public class ChromaticaNeo {

    public ChromaticaNeo(IEventBus bus) {
        ChromaticaCore.init();
    }
}
