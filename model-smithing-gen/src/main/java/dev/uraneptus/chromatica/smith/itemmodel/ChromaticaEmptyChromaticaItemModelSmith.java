package dev.uraneptus.chromatica.smith.itemmodel;

import dev.uraneptus.chromatica.smith.itemmodel.data.ChromaticaDatagenItemQuery;
import dev.uraneptus.chromatica.smith.itemmodel.data.ChromaticaItemModelSystemData;

import java.util.Collections;
import java.util.List;

public class ChromaticaEmptyChromaticaItemModelSmith extends ChromaticaItemModelSmith {
    public ChromaticaEmptyChromaticaItemModelSmith() {
        super(null);
    }

    @Override
    public List<ChromaticaItemModelSmithResult> act(ChromaticaItemModelSystemData data, ChromaticaDatagenItemQuery queried) {
        return Collections.emptyList();
    }
}
