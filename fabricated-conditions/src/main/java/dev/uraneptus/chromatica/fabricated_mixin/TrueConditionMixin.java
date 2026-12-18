package dev.uraneptus.chromatica.fabricated_mixin;

import dev.uraneptus.chromatica.ConvertibleCondition;
import dev.uraneptus.chromatica.fake_fabric.FabricTrueCondition;
import dev.uraneptus.chromatica.fake_fabric.FakeFabricCondition;
import net.neoforged.neoforge.common.conditions.TrueCondition;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(TrueCondition.class)
public class TrueConditionMixin implements ConvertibleCondition {

    @Override
    public FakeFabricCondition fabricatedconditions_convert() {
        return FabricTrueCondition.INSTANCE;
    }

}
