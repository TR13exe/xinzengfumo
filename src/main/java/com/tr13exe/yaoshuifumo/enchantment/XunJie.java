package com.tr13exe.yaoshuifumo.enchantment;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;

public class XunJie extends Enchantment
{
    public XunJie(Rarity xiyoudu, EnchantmentCategory zhuangbei, EquipmentSlot... lanwei) {
        super(xiyoudu, zhuangbei, lanwei);
    }
    @Override
    public int getMaxLevel(){return 2;}
    @Override
    public int getMinCost(int zuixiaofumo) {return zuixiaofumo * 3;}
    @Override
    public int getMaxCost(int zuidafumo){return zuidafumo * 3;}
}