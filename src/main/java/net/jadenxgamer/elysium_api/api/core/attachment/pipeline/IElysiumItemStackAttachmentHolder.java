package net.jadenxgamer.elysium_api.api.core.attachment.pipeline;

import net.jadenxgamer.elysium_api.api.core.attachment.ElysiumAttachmentType;
import org.jetbrains.annotations.Nullable;

public interface IElysiumItemStackAttachmentHolder {

    <T> @Nullable T elysium$getAttachment(ElysiumAttachmentType<T> type);

    <T> void elysium$setAttachment(ElysiumAttachmentType<T> type, @Nullable T value);

    <T> boolean elysium$hasAttachment(ElysiumAttachmentType<T> type);

    void elysium$copyAttachmentsFrom(IElysiumItemStackAttachmentHolder other);
}