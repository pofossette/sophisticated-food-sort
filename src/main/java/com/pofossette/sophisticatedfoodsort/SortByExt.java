package com.pofossette.sophisticatedfoodsort;

import net.p3pp3rf1y.sophisticatedcore.common.gui.SortBy;

public final class SortByExt {
    private static SortBy nutrition;

    private SortByExt() {
    }

    public static void setNutrition(SortBy value) {
        nutrition = value;
    }

    public static SortBy getNutrition() {
        if (nutrition == null) {
            // Ensure SortBy.<clinit>() has executed before reading the injected enum constant.
            SortBy.values();
        }
        return nutrition;
    }
}
