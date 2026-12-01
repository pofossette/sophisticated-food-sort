# Sophisticated Food Sort

Minecraft **1.20.1 (Forge)** addon for **Sophisticated Storage** (and **Sophisticated Backpacks**) that adds a **"Sort by Nutrition" (按饱食度排序)** mode to the storage panel's sort-mode toggle button.

## Sorting Rules

1. **Food items first**, ordered by **nutrition** (`FoodProperties.getNutrition()`) descending.
2. Ties broken by **saturation restored** (`nutrition * saturationModifier * 2`) descending.
3. Further ties broken by **display name**, then **registry ID**.
4. **Non-food items** follow after foods, ordered by display name then registry ID.

## Target Compatibility

- Minecraft `1.20.1` / Forge `47.4.x`
- `sophisticatedcore` `1.20.1-1.3.6.1514`+
- `sophisticatedstorage` `1.20.1-1.4.25.1488`+
- Optional: `sophisticatedbackpacks` `1.20.1-3.24.25.1566`+
