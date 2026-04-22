package com.drixwastaken.fusionarmor;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;


public class ModItem {
    public static final Item PINK_GARNET = reigsterItem("pink_garnet", new Item(new Item.Settings() .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FusionArmor.MOD_ID,"pink_garnet"))))); //creating the custom item

    private static Item reigsterItem(String name, Item item){
        return Registry.register(Registries.ITEM, Identifier.of(FusionArmor.MOD_ID, name), item);
    }
    public static void registeredModItems(){
        FusionArmor.LOGGER.info("Registering Mod Items for " + FusionArmor.MOD_ID); //imports class so that we can initialize it within the main thingy

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(fabricItemGroupEntries -> {
            fabricItemGroupEntries.add(PINK_GARNET) ;
        }); //adds "pink_garnet" into an item group before adding to creative
    }

    //armor
    public static final Item FUSED_HELMET = Registry.register(Registries.ITEM, Identifier.of(FusionArmor.MOD_ID, "fusion_helmet"), new Item(new Item.Settings()
            .armor(ModArmorMaterials.INSTANCE, EquipmentType.HELMET)
            .maxDamage(EquipmentType.HELMET.getMaxDamage(ModArmorMaterials.BASE_DURABILITY))));

    public static final Item FUSED_CHESTPLATE = Registry.register(Registries.ITEM, Identifier.of(FusionArmor.MOD_ID, "fusion_chestplate"), new Item(new Item.Settings()
            .armor(ModArmorMaterials.INSTANCE, EquipmentType.CHESTPLATE)
            .maxDamage(EquipmentType.CHESTPLATE.getMaxDamage(ModArmorMaterials.BASE_DURABILITY))));

    public static final Item FUSED_LEGGINGS = Registry.register(Registries.ITEM, Identifier.of(FusionArmor.MOD_ID, "fusion_leggings"), new Item(new Item.Settings()
            .armor(ModArmorMaterials.INSTANCE, EquipmentType.LEGGINGS)
            .maxDamage(EquipmentType.LEGGINGS.getMaxDamage(ModArmorMaterials.BASE_DURABILITY))));

    public static final Item FUSED_BOOTS = Registry.register(Registries.ITEM, Identifier.of(FusionArmor.MOD_ID, "fusion_boots"), new Item(new Item.Settings()
            .armor(ModArmorMaterials.INSTANCE, EquipmentType.BOOTS)
            .maxDamage(EquipmentType.BOOTS.getMaxDamage(ModArmorMaterials.BASE_DURABILITY))));
}
