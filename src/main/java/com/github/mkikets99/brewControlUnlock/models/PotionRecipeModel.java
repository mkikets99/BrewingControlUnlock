package com.github.mkikets99.brewControlUnlock.models;

import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionType;

import java.util.List;

public class PotionRecipeModel {
    private String name;
    private PotionType type;
    private Color color;
    private List<Material> orderCreate;
    private List<PotionEffect> effects;
    private int durationTicks = 3000;
    private int amplifier = 1;

    public PotionRecipeModel(String name, List<Material> orderCreate, List<PotionEffect> effects){
        this.name = name;
        this.orderCreate = orderCreate;
        this.effects = effects;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public PotionType getType() {
        return type;
    }

    public void setType(PotionType type) {
        this.type = type;
    }

    public List<Material> getOrderCreate() {
        return orderCreate;
    }

    public void setOrderCreate(List<Material> orderCreate) {
        this.orderCreate = orderCreate;
    }

    public List<PotionEffect> getEffects() {
        return effects;
    }

    public void setEffects(List<PotionEffect> effects) {
        this.effects = effects;
    }

    public int getDurationTicks() {
        return durationTicks;
    }

    public void setDurationTicks(int durationTicks) {
        this.durationTicks = durationTicks;
    }

    public int getAmplifier() {
        return amplifier;
    }

    public void setAmplifier(int amplifier) {
        this.amplifier = amplifier;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color potionColor) {
        this.color = potionColor;
    }
}
