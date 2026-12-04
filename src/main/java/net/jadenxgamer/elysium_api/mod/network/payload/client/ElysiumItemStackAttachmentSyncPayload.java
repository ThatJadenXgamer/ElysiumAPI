package net.jadenxgamer.elysium_api.mod.network.payload.client;

import net.jadenxgamer.elysium_api.api.network.payload.ElysiumPayload;
import net.jadenxgamer.elysium_api.api.network.payload.ElysiumPayloadType;
import net.jadenxgamer.elysium_api.api.network.pipeline.ElysiumStreamCodec;
import net.jadenxgamer.elysium_api.api.unification.ElysiumResourceLocation;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

public record ElysiumItemStackAttachmentSyncPayload(byte kind, int entityId, int containerId,
        int slot, ResourceLocation attachmentId, byte @Nullable [] data) implements ElysiumPayload {

    public static final byte KIND_CONTAINER = 0;
    public static final byte KIND_EQUIPMENT = 1;
    public static final byte KIND_ITEM_ENTITY = 2;

    public static final ElysiumPayloadType<ElysiumItemStackAttachmentSyncPayload> TYPE = ElysiumPayloadType.of(
            ElysiumResourceLocation.fromNamespaceAndPath("elysium_api", "itemstack_attachment_sync"),
            ElysiumStreamCodec.of(
                    (buf, payload) -> {
                        buf.writeByte(payload.kind());
                        buf.writeVarInt(payload.entityId());
                        buf.writeVarInt(payload.containerId());
                        buf.writeVarInt(payload.slot());
                        buf.writeResourceLocation(payload.attachmentId());
                        boolean present = payload.data() != null;
                        buf.writeBoolean(present);
                        if (present) buf.writeByteArray(payload.data());
                    },
                    buf -> {
                        byte kind = buf.readByte();
                        int entityId = buf.readVarInt();
                        int containerId = buf.readVarInt();
                        int slot = buf.readVarInt();
                        ResourceLocation attachmentId = buf.readResourceLocation();
                        boolean present = buf.readBoolean();
                        byte[] data = present ? buf.readByteArray() : null;
                        return new ElysiumItemStackAttachmentSyncPayload(kind, entityId, containerId, slot, attachmentId, data);
                    }
            )
    );

    @Override
    public ElysiumPayloadType<? extends ElysiumPayload> type() {
        return TYPE;
    }
}