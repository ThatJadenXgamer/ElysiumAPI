package net.jadenxgamer.elysium_api;

import com.mojang.serialization.Codec;
import net.jadenxgamer.elysium_api.api.registry.ElysiumRegHolder;
import net.jadenxgamer.elysium_api.api.registry.ElysiumRegistry;
import net.jadenxgamer.elysium_api.mod.registry.ElysiumRegistries;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class ElysiumAPI21 {
    public static final ElysiumRegistry<DataComponentType<?>> DATA_ATTACHMENTS = new ElysiumRegistry<>(Registries.DATA_COMPONENT_TYPE, ElysiumAPI.MOD_ID);

    public static final Supplier<DataComponentType<CompoundTag>> ELYSIUM_ATTACHMENTS = DATA_ATTACHMENTS.register("elysium_attachments", () ->
            DataComponentType.<CompoundTag>builder()
                    .persistent(CompoundTag.CODEC)
                    .networkSynchronized(ByteBufCodecs.COMPOUND_TAG)
                    .build());

    public static void setup21() {
        DATA_ATTACHMENTS.initialize();
    }

    public static <D> ElysiumRegHolder<DataComponentType<?>> registerComponentType(String name, UnaryOperator<DataComponentType.Builder<D>> builder) {
        return DATA_ATTACHMENTS.register(name, () -> builder.apply(DataComponentType.builder()).build());
    }
}