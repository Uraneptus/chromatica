package dev.uraneptus.chromatica.platform;

import net.neoforged.neoforge.data.loading.DatagenModLoader;

public class ChromaticaPlatHelperImpl implements ChromaticaPlatHelper {

    @Override
    public boolean isDuringDatagen() {
        return DatagenModLoader.isRunningDataGen();
    }
}
