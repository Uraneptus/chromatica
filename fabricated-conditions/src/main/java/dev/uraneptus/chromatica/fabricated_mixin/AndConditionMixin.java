package dev.uraneptus.chromatica.fabricated_mixin;

import dev.uraneptus.chromatica.ConvertibleCondition;
import dev.uraneptus.chromatica.FabricatedConditionsModule;
import dev.uraneptus.chromatica.fake_fabric.FabricAndCondition;
import dev.uraneptus.chromatica.fake_fabric.FakeFabricCondition;
import net.neoforged.neoforge.common.conditions.AndCondition;
import net.neoforged.neoforge.common.conditions.ICondition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import java.util.List;
import java.util.Objects;

@Mixin(AndCondition.class)
public abstract class AndConditionMixin implements ConvertibleCondition {
    @Shadow
    public abstract List<ICondition> children();

    @Override
    public FakeFabricCondition fabricatedconditions_convert() {
        List<FakeFabricCondition> children = children().stream()
                .map(ConvertibleCondition.class::cast)
                .map(ConvertibleCondition::fabricatedconditions_convert)
                .filter(Objects::nonNull)
                .toList();
        if (children.isEmpty()) {
            FabricatedConditionsModule.LOGGER.warn("Empty AND condition list");
        }
        return new FabricAndCondition(children);
    }
}
