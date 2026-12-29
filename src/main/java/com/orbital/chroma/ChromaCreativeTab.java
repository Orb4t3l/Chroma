package com.orbital.chroma;

import com.orbital.chroma.registry.ChromaItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class ChromaCreativeTab {

    public static final DeferredRegister<CreativeModeTab> REGISTRY =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ChromaMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> CHROMA_TAB = REGISTRY.register("chroma",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.chroma"))
                    .icon(() -> new ItemStack(ChromaItems.DYEING_TABLE.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ChromaItems.DYEING_TABLE.get());
                        output.accept(ChromaItems.CHROMA_BRUSH.get());
                        output.accept(ChromaItems.CHROMA_WOOL.get());
                        output.accept(ChromaItems.CHROMA_CARPET.get());
                        output.accept(ChromaItems.CHROMA_CONCRETE.get());
                        output.accept(ChromaItems.CHROMA_CONCRETE_POWDER.get());
                        output.accept(ChromaItems.CHROMA_TERRACOTTA.get());
                        output.accept(ChromaItems.CHROMA_STAINED_GLASS.get());
                        output.accept(ChromaItems.CHROMA_STAINED_GLASS_PANE.get());
                        output.accept(ChromaItems.CHROMA_BANNER.get());
                    })
                    .build());

    private ChromaCreativeTab() {}
}