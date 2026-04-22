package com.drixwastaken.fusionarmor;

import net.minecraft.entity.EquipmentTable;
import net.minecraft.item.Item;
import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.sound.SoundEvents;
import org.spongepowered.asm.mixin.Final;

import java.util.Map;

public class ModArmorMaterials {
    public static final int BASE_DURABILITY = 1;
    public static final RegistryKey<EquipmentAsset> MOD_ARMOR_MATERIAL_KEY = RegistryKey.of(EquipmentAssetKeys.REGISTRY_KEY, Identifier.of(FusionArmor.MOD_ID, "fusion"));
    //tagkey which creates a category for items that can repair the fusion armor
    public static final TagKey<Item> REPAIRS_FUSION_ARMOR = TagKey.of(RegistryKeys.ITEM, Identifier.of(FusionArmor.MOD_ID, "repairs_fusion_armor"));
    //create stats for armor basically in an instance
    public static final ArmorMaterial INSTANCE =    new ArmorMaterial(BASE_DURABILITY,
            Map.of(EquipmentType.HELMET, 3, EquipmentType.CHESTPLATE, 8,
                    EquipmentType.LEGGINGS, 6, EquipmentType.BOOTS, 3), 5, SoundEvents.ITEM_ARMOR_EQUIP_IRON, 0.0F, 0.0F, REPAIRS_FUSION_ARMOR, MOD_ARMOR_MATERIAL_KEY);
    
}
