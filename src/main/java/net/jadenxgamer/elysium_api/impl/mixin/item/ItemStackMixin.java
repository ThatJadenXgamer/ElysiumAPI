package net.jadenxgamer.elysium_api.impl.mixin.item;

import net.jadenxgamer.elysium_api.api.core.attachment.ElysiumAttachmentType;
import net.jadenxgamer.elysium_api.api.core.attachment.pipeline.IElysiumItemStackAttachmentHolder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.HashMap;
import java.util.Map;

// asphodel::mixin -> loader=* -> file=elysium_api.mixins.json, env=common
@Mixin(ItemStack.class)
public abstract class ItemStackMixin implements IElysiumItemStackAttachmentHolder {

    @Unique
    private Map<ResourceLocation, Object> elysium$attachments;

    @Unique
    private Map<ResourceLocation, Object> elysium$attachments() {
        if (this.elysium$attachments == null) this.elysium$attachments = new HashMap<>();
        return this.elysium$attachments;
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> @Nullable T elysium$getAttachment(ElysiumAttachmentType<T> type) {
        return (T) this.elysium$attachments().get(type.id());
    }

    @Override
    public <T> void elysium$setAttachment(ElysiumAttachmentType<T> type, @Nullable T value) {
        if (value == null) {
            this.elysium$attachments().remove(type.id());
        } else {
            this.elysium$attachments().put(type.id(), value);
        }
    }

    @Override
    public <T> boolean elysium$hasAttachment(ElysiumAttachmentType<T> type) {
        return this.elysium$attachments().containsKey(type.id());
    }

    @Override
    public void elysium$copyAttachmentsFrom(IElysiumItemStackAttachmentHolder other) {
        if (other == this) return;
        Map<ResourceLocation, Object> source = ((ItemStackMixin) other).elysium$attachments();
        Map<ResourceLocation, Object> target = this.elysium$attachments();
        target.clear();
        target.putAll(source);
    }

    @Inject(method = "copy", at = @At("RETURN"))
    private void elysium$copyAttachments(CallbackInfoReturnable<ItemStack> cir) {
        ItemStack copy = cir.getReturnValue();
        ((IElysiumItemStackAttachmentHolder) (Object) copy).elysium$copyAttachmentsFrom(this);
    }

    @Inject(method = "split", at = @At("RETURN"))
    private void elysium$splitAttachments(CallbackInfoReturnable<ItemStack> cir) {
        ItemStack split = cir.getReturnValue();
        ((IElysiumItemStackAttachmentHolder) (Object) split).elysium$copyAttachmentsFrom(this);
    }
}