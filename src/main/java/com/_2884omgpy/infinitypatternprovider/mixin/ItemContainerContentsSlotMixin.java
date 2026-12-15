package com._2884omgpy.infinitypatternprovider.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(targets = "net.minecraft.world.item.component.ItemContainerContents$Slot")
public abstract class ItemContainerContentsSlotMixin
{
    @ModifyConstant(method = "lambda$static$0(Lcom/mojang/serialization/codecs/RecordCodecBuilder$Instance;)Lcom/mojang/datafixers/kinds/App;", constant = @Constant(intValue = 255), remap = false)
    private static int infinityPatternProvider$cancelSlotIndexLimit(int original)
    {
        return Integer.MAX_VALUE;
    }
}
