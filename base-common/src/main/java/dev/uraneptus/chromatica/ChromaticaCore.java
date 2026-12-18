package dev.uraneptus.chromatica;

import dev.uraneptus.chromatica.platform.ChromaticaPlatHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ServiceLoader;

public class ChromaticaCore {
    public static final String ID = "chromatica";
    public static final String NAME = "Chromatica";
    public static final Logger LOG = LoggerFactory.getLogger(NAME);

    public static final ChromaticaPlatHelper PLAT_HELPER = load(ChromaticaPlatHelper.class);

    public static void init() {}

    public static <T> T load(Class<T> clazz) {
        final T loadedService = ServiceLoader.load(clazz).findFirst().orElseThrow(() -> new NullPointerException("Failed to load service for " + clazz.getName()));
        LOG.debug("Loaded {} for service {}", loadedService, clazz);
        return loadedService;
    }
}
