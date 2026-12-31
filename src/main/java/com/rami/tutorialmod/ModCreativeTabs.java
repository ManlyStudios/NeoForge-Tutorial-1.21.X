package com.rami.tutorialmod;

import com.rami.tutorialmod.item.ModItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            TutorialMod.MOD_ID
    );
    public static final Supplier<CreativeModeTab> EXAMPLE_TAB = CREATIVE_MODE_TABS.register(
            "example",
            () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup." + TutorialMod.MOD_ID + ".example"))
            .icon(() -> new ItemStack(ModItems.BISMUTH.get()))
            .displayItems((params, output) -> {
                output.accept(ModItems.BISMUTH.get());
                output.accept(ModItems.RAW_BISMUTH.get());
            })
            .build()
    );

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
