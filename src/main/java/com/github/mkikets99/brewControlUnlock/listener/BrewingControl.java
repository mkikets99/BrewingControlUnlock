package com.github.mkikets99.brewControlUnlock.listener;

import com.github.mkikets99.brewControlUnlock.BrewControlUnlock;
import com.github.mkikets99.brewControlUnlock.models.PotionRecipeModel;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.BrewEvent;
import org.bukkit.inventory.BrewerInventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionType;

import java.util.ArrayList;
import java.util.List;

public class BrewingControl implements Listener {

    BrewControlUnlock bcu;

    public BrewingControl(BrewControlUnlock _bcu) {
        bcu = _bcu;
    }

    // Luck Potion = Glistering -> Phantom -> Blaze Powder | Thick
    // Unluck Potion = Stone -> Slime -> Spider eye | Mundane
    @EventHandler
    public void onBrew(BrewEvent event) {
        BrewerInventory bi = event.getContents();
        ItemStack ingr = bi.getIngredient();

        for (ItemStack is : bi.getContents()) {
            if (is != null && is.getType() == Material.POTION) {
                PotionMeta pm = (PotionMeta) is.getItemMeta();
                if (pm == null) continue;
                PotionType baseType = pm.getBasePotionType();
                if (baseType != PotionType.WATER && baseType != PotionType.AWKWARD) continue;
                event.setCancelled(true);

                PersistentDataContainer pdc = pm.getPersistentDataContainer();
                int step = pdc.getOrDefault(NamespacedKey.fromString("ingr.step"), PersistentDataType.INTEGER, 0);
                if (step == 0 && pm.getBasePotionType() != PotionType.WATER) {
                    event.setCancelled(false);
                    continue;
                }
                List<PotionRecipeModel> customPotions = bcu.getpR().getCustomPotions();
                List<Material> currentStepMaterial = customPotions.stream().map(e -> e.getOrderCreate().get(step)).toList();
                if (currentStepMaterial.contains(ingr.getType())) {
                    List<PotionRecipeModel> prmList = customPotions.stream().filter(e -> e.getOrderCreate().get(step) == ingr.getType()).toList();
                    ArrayList<String> doneRecipe = new ArrayList<>();
                    for (int i = 0; i < step; i++) {
                        doneRecipe.add(pdc.get(NamespacedKey.fromString("ingr.part" + i), PersistentDataType.STRING));
                    }
                    doneRecipe.add(ingr.getType().toString());

                    for( PotionRecipeModel prm : prmList) {
                        List<Material> recipeOrder = prm.getOrderCreate();
                        if (recipeOrder.size() == step + 1) {
                            if (doneRecipe.equals(recipeOrder.stream().map(Material::toString).toList())) {
                                prm.getEffects().forEach(effect -> pm.addCustomEffect(effect, true));
                                pm.setDisplayName(prm.getName());
                                pm.setBasePotionType(prm.getType());
                                pm.setColor(prm.getColor());
                                bi.setIngredient(null);
                                is.setItemMeta(pm);
                                continue;
                            }
                        } else {
                            pdc.set(NamespacedKey.fromString("ingr.part" + step), PersistentDataType.STRING, ingr.getType().toString());
                            pm.setBasePotionType(PotionType.AWKWARD);
                        }
                    }
                    pdc.set(NamespacedKey.fromString("ingr.step"), PersistentDataType.INTEGER, step + 1);
                    bi.setIngredient(null);
                } else {
                    if (step == 0) {
                        event.setCancelled(false);
                    } else {
                        pm.setBasePotionType(Math.random() < 0.5 ? PotionType.MUNDANE : PotionType.THICK);
                        bi.setIngredient(null);
                    }
                }
                is.setItemMeta(pm);
            }
        }
    }

}
