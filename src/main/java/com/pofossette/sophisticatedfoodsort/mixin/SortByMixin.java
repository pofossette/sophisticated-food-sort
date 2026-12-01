package com.pofossette.sophisticatedfoodsort.mixin;

import com.google.common.collect.ImmutableMap;
import com.pofossette.sophisticatedfoodsort.SortByExt;
import net.p3pp3rf1y.sophisticatedcore.common.gui.SortBy;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

@Mixin(value = SortBy.class, remap = false)
public abstract class SortByMixin {
    @Shadow
    @Final
    @Mutable
    private static SortBy[] $VALUES;

    @Shadow
    @Final
    @Mutable
    private static Map<String, SortBy> NAME_VALUES;

    @Shadow
    @Final
    @Mutable
    private static SortBy[] VALUES;

    @Invoker("<init>")
    private static SortBy sophisticatedfoodsort$init(String enumName, int ordinal, String name) {
        throw new AssertionError();
    }

    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void sophisticatedfoodsort$addNutritionSort(CallbackInfo ci) {
        int nextOrdinal = $VALUES.length;
        SortBy nutrition = sophisticatedfoodsort$init("NUTRITION", nextOrdinal, "nutrition");
        SortByExt.setNutrition(nutrition);

        SortBy[] expanded = Arrays.copyOf($VALUES, nextOrdinal + 1);
        expanded[nextOrdinal] = nutrition;
        $VALUES = expanded;
        VALUES = expanded;

        Map<String, SortBy> map = new LinkedHashMap<>(NAME_VALUES);
        map.put("nutrition", nutrition);
        NAME_VALUES = ImmutableMap.copyOf(map);
    }
}
