package net.jadenxgamer.elysium_api.mod.network;

import net.jadenxgamer.elysium_api.ElysiumAPI;
import net.jadenxgamer.elysium_api.api.core.attachment.pipeline.ElysiumAttachmentSyncDispatcher;
import net.jadenxgamer.elysium_api.api.network.ElysiumNetwork;
import net.jadenxgamer.elysium_api.api.network.ElysiumNetworkRegistry;
import net.jadenxgamer.elysium_api.mod.network.payload.client.*;
import net.jadenxgamer.elysium_api.mod.network.payload.server.PingC2SPayload;

public class ElysiumNetworking {

    public static void init() {
        ElysiumNetwork.register(ElysiumAPI.MOD_ID, ElysiumNetworking::registerPayloads);
    }

    public static void registerPayloads(ElysiumNetworkRegistry registry) {
        // TO CLIENT
        registry.registerS2C(PingS2CPayload.TYPE, PingS2CPayload::handleDataOnClient);
        registry.registerS2C(ConfigSyncPayload.TYPE, ConfigSyncPayload::handleDataOnClient);
        registry.registerS2C(ElysiumEntityAttachmentSyncPayload.TYPE, ElysiumAttachmentSyncDispatcher::onClientReceiveEntity);
        registry.registerS2C(ElysiumBlockEntityAttachmentSyncPayload.TYPE, ElysiumAttachmentSyncDispatcher::onClientReceiveBlockEntity);
        registry.registerS2C(ElysiumChunkAttachmentSyncPayload.TYPE, ElysiumAttachmentSyncDispatcher::onClientReceiveChunk);
        registry.registerS2C(ElysiumItemStackAttachmentSyncPayload.TYPE, ElysiumAttachmentSyncDispatcher::onClientReceiveItemStack);

        // TO SERVER
        registry.registerC2S(PingC2SPayload.TYPE, PingC2SPayload::handleDataOnServer);

        // BIDIRECTIONAL
    }
}