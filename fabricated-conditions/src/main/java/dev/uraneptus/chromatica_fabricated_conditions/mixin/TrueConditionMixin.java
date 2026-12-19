package dev.uraneptus.chromatica_fabricated_conditions.mixin;

import dev.uraneptus.chromatica_fabricated_conditions.ConvertibleCondition;
import dev.uraneptus.chromatica_fabricated_conditions.fake_fabric.FabricTrueCondition;
import dev.uraneptus.chromatica_fabricated_conditions.fake_fabric.FakeFabricCondition;
import net.neoforged.neoforge.common.conditions.TrueCondition;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(TrueCondition.class)
public class TrueConditionMixin implements ConvertibleCondition {

    @Override
    public FakeFabricCondition fabricatedconditions_convert() {
        return FabricTrueCondition.INSTANCE;
    }

}
