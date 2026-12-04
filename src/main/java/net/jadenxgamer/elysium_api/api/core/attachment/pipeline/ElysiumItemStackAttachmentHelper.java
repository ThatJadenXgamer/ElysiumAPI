package net.jadenxgamer.elysium_api.api.core.attachment.pipeline;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.jadenxgamer.elysium_api.ElysiumAPI;
import net.jadenxgamer.elysium_api.api.core.attachment.ElysiumAttachmentType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.Internal
public final class ElysiumItemStackAttachmentHelper {

    // asphodel::patch -> version=1.20.1 -> id=p20
    // asphodel::patch -> version=1.21.1 -> id=p21

    private ElysiumItemStackAttachmentHelper() {}

    public static <T> T get(ItemStack stack, ElysiumAttachmentType<T> type) {
        if (stack.isEmpty()) return type.defaultValue().get();
        if (!type.isPersistent()) {
            T value = holder(stack).elysium$getAttachment(type);
            return value != null ? value : type.defaultValue().get();
        }
        CompoundTag blob = getContainer(stack);
        if (blob == null) return type.defaultValue().get();
        String key = type.id().toString();
        if (!blob.contains(key)) return type.defaultValue().get();
        T decoded = decode(type, blob.get(key));
        return decoded == null ? type.defaultValue().get() : decoded;
    }

    public static <T> void set(ItemStack stack, ElysiumAttachmentType<T> type, @Nullable T value) {
        if (stack.isEmpty()) return;
        if (value == null) {
            remove(stack, type);
            return;
        }
        if (!type.isPersistent()) {
            holder(stack).elysium$setAttachment(type, value);
            return;
        }
        CompoundTag blob = getContainer(stack);
        if (blob == null) blob = new CompoundTag();
        String key = type.id().toString();
        if (value.equals(type.defaultValue().get())) {
            blob.remove(key);
        } else {
            Tag encoded = encode(type, value);
            if (encoded == null) return;
            blob.put(key, encoded);
        }
        setContainer(stack, blob);
    }

    public static <T> boolean has(ItemStack stack, ElysiumAttachmentType<T> type) {
        if (stack.isEmpty()) return false;
        if (!type.isPersistent()) return holder(stack).elysium$hasAttachment(type);
        CompoundTag blob = getContainer(stack);
        return blob != null && blob.contains(type.id().toString());
    }

    public static <T> void remove(ItemStack stack, ElysiumAttachmentType<T> type) {
        if (stack.isEmpty()) return;
        if (!type.isPersistent()) {
            holder(stack).elysium$setAttachment(type, null);
            return;
        }
        CompoundTag blob = getContainer(stack);
        if (blob == null) return;
        blob.remove(type.id().toString());
        setContainer(stack, blob);
    }

    private static IElysiumItemStackAttachmentHolder holder(ItemStack stack) {
        if ((Object) stack instanceof IElysiumItemStackAttachmentHolder holder) return holder;
        throw new IllegalStateException("For whatever reason the ItemStackAttachmentHolder has not been properly initalized.");
    }

    @SuppressWarnings("unchecked")
    private static <T> Tag encode(ElysiumAttachmentType<T> type, T value) {
        DataResult<Tag> result = ((Codec<T>) type.codec()).encodeStart(NbtOps.INSTANCE, value);
        return result.resultOrPartial(err -> ElysiumAPI.LOGGER.warn("Failed to encode ItemStack attachment {}: {}", type.id(), err)).orElse(null);
    }

    @SuppressWarnings("unchecked")
    private static <T> T decode(ElysiumAttachmentType<T> type, Tag tag) {
        DataResult<T> result = ((Codec<T>) type.codec()).parse(NbtOps.INSTANCE, tag);
        return result.resultOrPartial(err -> ElysiumAPI.LOGGER.warn("Failed to decode ItemStack attachment {}: {}", type.id(), err)).orElse(null);
    }

    public static CompoundTag getContainer(ItemStack stack) {
        // mass*p20 play
//        CompoundTag tag = stack.getTag();
//        if (tag == null || !tag.contains("elysium_attachments", Tag.TAG_COMPOUND)) return null;
//        return tag.getCompound("elysium_attachments").copy();
        // mass*p20 pause

        // mass*p21 play
//        CompoundTag blob = stack.get(net.jadenxgamer.elysium_api.ElysiumAPI.ELYSIUM_ATTACHMENTS.get());
//        return blob == null ? null : blob.copy();
        // mass*p21 pause
        throw new IllegalStateException("getContainer() was not implemented on this platform"); // remove*p20 || p21
    }

    public static void setContainer(ItemStack stack, CompoundTag blob) {
        // mass*p20 play
//        CompoundTag tag = stack.getTag();
//        if (blob == null || blob.isEmpty()) {
//            if (tag != null) {
//                tag.remove("elysium_attachments");
//                if (tag.isEmpty()) stack.setTag(null);
//            }
//            return;
//        }
//        if (tag == null) {
//            tag = new CompoundTag();
//            stack.setTag(tag);
//        }
//        tag.put("elysium_attachments", blob.copy());
        // mass*p20 pause

        // mass*p21 play
//        if (blob == null || blob.isEmpty()) {
//            stack.remove(net.jadenxgamer.elysium_api.ElysiumAPI.ELYSIUM_ATTACHMENTS.get());
//        } else stack.set(net.jadenxgamer.elysium_api.ElysiumAPI.ELYSIUM_ATTACHMENTS.get(), blob.copy());
        // mass*p21 pause
        throw new IllegalStateException("setContainer() was not implemented on this platform"); // remove*p20 || p21
    }
}