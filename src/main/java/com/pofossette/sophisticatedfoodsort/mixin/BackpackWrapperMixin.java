package com.pofossette.sophisticatedfoodsort.mixin;

import com.pofossette.sophisticatedfoodsort.FoodInventorySorter;
import com.pofossette.sophisticatedfoodsort.SortByExt;
import net.p3pp3rf1y.sophisticatedcore.api.IStorageWrapper;
import net.p3pp3rf1y.sophisticatedcore.inventory.ItemStackKey;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Comparator;
import java.util.Map;

@Pseudo
@Mixin(targets = "net.p3pp3rf1y.sophisticatedbackpacks.backpack.wrapper.BackpackWrapper", remap = false)
public abstract class BackpackWrapperMixin {
    @Inject(method = "getComparator", at = @At("HEAD"), cancellable = true, require = 0)
    private void sophisticatedfoodsort$getComparator(CallbackInfoReturnable<Comparator<Map.Entry<ItemStackKey, Integer>>> cir) {
        if (((IStorageWrapper) this).getSortBy() == SortByExt.getNutrition()) {
            cir.setReturnValue(FoodInventorySorter.BY_NUTRITION);
        }
    }
}
