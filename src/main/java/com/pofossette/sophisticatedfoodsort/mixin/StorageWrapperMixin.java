package com.pofossette.sophisticatedfoodsort.mixin;

import com.pofossette.sophisticatedfoodsort.FoodInventorySorter;
import com.pofossette.sophisticatedfoodsort.SortByExt;
import net.p3pp3rf1y.sophisticatedcore.common.gui.SortBy;
import net.p3pp3rf1y.sophisticatedcore.inventory.ItemStackKey;
import net.p3pp3rf1y.sophisticatedstorage.block.StorageWrapper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Comparator;
import java.util.Map;

@Mixin(value = StorageWrapper.class, remap = false)
public abstract class StorageWrapperMixin {
    @Shadow
    public abstract SortBy getSortBy();

    @Inject(method = "getComparator", at = @At("HEAD"), cancellable = true)
    private void sophisticatedfoodsort$getComparator(CallbackInfoReturnable<Comparator<Map.Entry<ItemStackKey, Integer>>> cir) {
        if (getSortBy() == SortByExt.getNutrition()) {
            cir.setReturnValue(FoodInventorySorter.BY_NUTRITION);
        }
    }
}
