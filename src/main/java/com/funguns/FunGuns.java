package com.funguns;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod("funguns")
public class FunGuns {
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, "funguns");

    public static final RegistryObject<Item> SCAR = gun("scar_l", GunType.SCAR);
    public static final RegistryObject<Item> AK = gun("ak47", GunType.AK);
    public static final RegistryObject<Item> FLAME = gun("flamethrower", GunType.FLAME);
    public static final RegistryObject<Item> FREEZE = gun("freeze_ray", GunType.FREEZE);

    private static RegistryObject<Item> gun(String name, GunType type) {
        return ITEMS.register(name, () -> new GunItem(type, new Item.Properties().stacksTo(1)));
    }

    public FunGuns() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(bus);
        bus.addListener(this::addToTab);
    }

    private void addToTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(SCAR);
            event.accept(AK);
            event.accept(FLAME);
            event.accept(FREEZE);
        }
    }
}
