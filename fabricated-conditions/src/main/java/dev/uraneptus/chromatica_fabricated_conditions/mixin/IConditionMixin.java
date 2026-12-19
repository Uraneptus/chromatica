package dev.uraneptus.chromatica_fabricated_conditions.mixin;

import dev.uraneptus.chromatica_fabricated_conditions.ConvertibleCondition;
import net.neoforged.neoforge.common.conditions.ICondition;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ICondition.class)
public interface IConditionMixin extends ConvertibleCondition {



}
