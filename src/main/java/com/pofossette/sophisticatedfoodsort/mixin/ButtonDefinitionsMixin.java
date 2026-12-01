package com.pofossette.sophisticatedfoodsort.mixin;

import com.pofossette.sophisticatedfoodsort.SophisticatedFoodSortMod;
import com.pofossette.sophisticatedfoodsort.SortByExt;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.p3pp3rf1y.sophisticatedcore.client.gui.controls.ButtonDefinition;
import net.p3pp3rf1y.sophisticatedcore.client.gui.controls.ButtonDefinitions;
import net.p3pp3rf1y.sophisticatedcore.client.gui.controls.ToggleButton;
import net.p3pp3rf1y.sophisticatedcore.client.gui.utils.Dimension;
import net.p3pp3rf1y.sophisticatedcore.client.gui.utils.TextureBlitData;
import net.p3pp3rf1y.sophisticatedcore.client.gui.utils.UV;
import net.p3pp3rf1y.sophisticatedcore.common.gui.SortBy;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.EnumMap;
import java.util.Map;

@Mixin(value = ButtonDefinitions.class, remap = false)
public abstract class ButtonDefinitionsMixin {
    @Shadow
    @Final
    @Mutable
    public static ButtonDefinition.Toggle<SortBy> SORT_BY;

    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void sophisticatedfoodsort$addNutritionButton(CallbackInfo ci) {
        Map<SortBy, ToggleButton.StateData> updated = new EnumMap<>(SortBy.class);
        updated.putAll(SORT_BY.getStateData());
        updated.put(
            SortByExt.getNutrition(),
            new ToggleButton.StateData(
                new TextureBlitData(
                    new ResourceLocation(SophisticatedFoodSortMod.MOD_ID, "textures/gui/sort_by_nutrition.png"),
                    new Dimension(12, 12),
                    new UV(0, 0),
                    Dimension.SQUARE_12
                ),
                Component.translatable("gui.sophisticatedfoodsort.buttons.sort_by_nutrition")
            )
        );
        SORT_BY = ButtonDefinitions.createSmallToggleButtonDefinition(updated);
    }
}
