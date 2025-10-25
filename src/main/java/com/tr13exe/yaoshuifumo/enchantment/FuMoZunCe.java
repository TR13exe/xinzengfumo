package com.tr13exe.yaoshuifumo.enchantment;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class FuMoZunCe
{
    public static final DeferredRegister<Enchantment> FUMOZHUCEQI = DeferredRegister.create(ForgeRegistries.ENCHANTMENTS,"yaoshuifumo");
    public static final RegistryObject<Enchantment> ZHONGDUFUMO = FUMOZHUCEQI.register("zhongdufumo",()->
            new ZhongDu(Enchantment.Rarity.RARE, EnchantmentCategory.DIGGER, EquipmentSlot.MAINHAND));
    public static final RegistryObject<Enchantment> DIAOLINGFUMO = FUMOZHUCEQI.register("diaolingfumo",()->
            new DiaoLing(Enchantment.Rarity.VERY_RARE, EnchantmentCategory.DIGGER, EquipmentSlot.MAINHAND));
    public static final RegistryObject<Enchantment> XUNJIEFUMO = FUMOZHUCEQI.register("xunjie",()->
            new XunJie(Enchantment.Rarity.RARE, EnchantmentCategory.ARMOR_FEET, EquipmentSlot.FEET));
    public static void register (IEventBus zhuce)
    {
        FUMOZHUCEQI.register(zhuce);
    }
}
