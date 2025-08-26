package com.github.mkikets99.brewControlUnlock.registries;

import com.github.mkikets99.brewControlUnlock.ConfigManager;
import com.github.mkikets99.brewControlUnlock.models.PotionRecipeModel;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.potion.PotionType;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class PotionRegistry {
    private final List<PotionRecipeModel> custom_potions = new ArrayList<>();

    public PotionRegistry(){}

    public void addRecipe(PotionRecipeModel prm){
        custom_potions.add(prm);
    }

    public void loadRecipes(){
        FileConfiguration fc = ConfigManager.getManager().getConfig();

        List<Map<?, ?>> potions = (List<Map<?, ?>>) fc.getList("potions");

        if (potions == null) return;

        for (Map<?, ?> potionMap : potions) {
            // Name
            String potionName = (String) potionMap.get("name");
            if (potionName == null) continue;

            PotionType potionBase = PotionType.valueOf((String) potionMap.get("baseType"));
            Color potionColor = Color.WHITE;
            if(potionMap.containsKey("color")) {
                Map<String, Integer> colorsMap = (Map<String, Integer>) potionMap.get("color");
                potionColor = Color.fromRGB(colorsMap.get("r"),colorsMap.get("g"),colorsMap.get("b"));
            }
//            PotionType.FIRE_RESISTANCE
//            PotionEffectType.REGENERATION
//            Material.MAGMA
            // ---- Effects ----
            List<PotionEffect> effectTypes = new ArrayList<>();
            List<Map<?, ?>> effects = (List<Map<?, ?>>) potionMap.get("effects");

            if (effects != null) {
                for (Map<?, ?> effectData : effects) {
                    String effectType = (String) effectData.get("type");
                    int duration  = effectData.containsKey("duration")
                            ? ((Number) effectData.get("duration")).intValue()
                            : 20;
                    int amplifier = effectData.containsKey("amplifier")
                            ? ((Number) effectData.get("amplifier")).intValue()
                            : 0;

                    PotionEffectType type = PotionEffectType.getByName(effectType.toUpperCase());
                    if (type != null) {
                        effectTypes.add(new PotionEffect(type, duration, amplifier));
                    }
                }
            }

            // ---- Recipe ----
            List<String> recipeStrings = (List<String>) potionMap.get("recipe");
            List<Material> recipeItems = new ArrayList<>();
            if (recipeStrings != null) {
                for (String itemName : recipeStrings) {
                    Material mat = Material.matchMaterial(itemName);
                    if (mat != null) recipeItems.add(mat);
                }
            }
            // Now you have the potion name, effects, and the recipe items
            PotionRecipeModel prm = new PotionRecipeModel(potionName,recipeItems,effectTypes);
            prm.setType(potionBase);
            prm.setColor(potionColor);
            this.custom_potions.add(prm);
        }

    }

    public List<PotionRecipeModel> getCustomPotions() {
        return custom_potions;
    }
}
