package com.pofossette.sophisticatedfoodsort;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;
import net.p3pp3rf1y.sophisticatedcore.inventory.ItemStackKey;

import java.util.Comparator;
import java.util.Map;

public final class FoodInventorySorter {
    private FoodInventorySorter() {
    }

    /**
     * Sorts food items before non-food items, ordered by nutrition descending,
     * then saturation restored descending, then display name and registry id.
     */
    public static final Comparator<Map.Entry<ItemStackKey, Integer>> BY_NUTRITION = (first, second) -> {
        ItemStack firstStack = first.getKey().getStack();
        ItemStack secondStack = second.getKey().getStack();

        FoodProperties firstFood = firstStack.getFoodProperties(null);
        FoodProperties secondFood = secondStack.getFoodProperties(null);

        int firstNutrition = firstFood != null ? firstFood.getNutrition() : 0;
        int secondNutrition = secondFood != null ? secondFood.getNutrition() : 0;

        boolean firstIsFood = firstFood != null && firstNutrition > 0;
        boolean secondIsFood = secondFood != null && secondNutrition > 0;

        if (firstIsFood != secondIsFood) {
            return firstIsFood ? -1 : 1;
        }

        if (firstIsFood) {
            int nutritionCmp = Integer.compare(secondNutrition, firstNutrition);
            if (nutritionCmp != 0) {
                return nutritionCmp;
            }

            float firstSaturation = firstNutrition * firstFood.getSaturationModifier() * 2.0f;
            float secondSaturation = secondNutrition * secondFood.getSaturationModifier() * 2.0f;
            int saturationCmp = Float.compare(secondSaturation, firstSaturation);
            if (saturationCmp != 0) {
                return saturationCmp;
            }
        }

        int nameCmp = firstStack.getHoverName().getString().compareTo(secondStack.getHoverName().getString());
        if (nameCmp != 0) {
            return nameCmp;
        }

        ResourceLocation firstKey = ForgeRegistries.ITEMS.getKey(firstStack.getItem());
        ResourceLocation secondKey = ForgeRegistries.ITEMS.getKey(secondStack.getItem());
        String firstId = firstKey != null ? firstKey.toString() : "";
        String secondId = secondKey != null ? secondKey.toString() : "";
        return firstId.compareTo(secondId);
    };
}
