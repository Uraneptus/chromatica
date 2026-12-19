package dev.uraneptus.chromatica_fabricated_conditions.fake_fabric;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import dev.uraneptus.chromatica_fabricated_conditions.FabricatedConditionsModule;

import java.util.List;
import java.util.function.Function;

public interface FakeFabricCondition {
    Codec<FakeFabricCondition> CODEC = FabricatedConditionsModule.CONDITION_SERIALIZERS.byNameCodec()
            .dispatch("condition", FakeFabricCondition::codec, Function.identity());
    Codec<List<FakeFabricCondition>> LIST_CODEC = CODEC.listOf();

    MapCodec<? extends FakeFabricCondition> codec();
}
