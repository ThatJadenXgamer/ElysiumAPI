package net.jadenxgamer.elysium_api.api.core.extensions;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.piglin.PiglinAi;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

/**
 * A cross-loader and cross-version extension interface for {@code Item} that
 * unifies the previously fragmented item and stack APIs into a single
 * consistent surface.
 * <p>
 * Both Forge and NeoForge ship their own extension interfaces with overlapping
 * but incompatible methods, while Fabric exposes no equivalent hooks at all and
 * vanilla itself inlines many item interactions directly at their callsites.
 * This interface collapses all three cases into one set of {@code elysium*}
 * methods that are consulted regardless of which loader or Minecraft version is
 * running underneath.
 * <p>
 * In practice this means mod developers writing a {@code Item} subclass can override
 * any one of these methods and have that override take effect on Fabric, Forge, and
 * NeoForge, on both 1.20.1 and 1.21.1. Our unified methods are wired up through
 * three complementary pipelines:
 * <ul>
 *     <li>On NeoForge and Forge, the loader's own extension interface methods
 *     delegate here, so mods written against either loader's established
 *     conventions continue to work without any changes. Additionally, some methods on
 *     Forge-side got modernized to receive parity from Neo's implementations and standards.</li>
 *     <li>On Fabric, vanilla callsites that would otherwise never consult these
 *     behaviors are patched to route through the same methods, granting
 *     Fabric parity with the extension-only features that were previously
 *     exclusive to Forge-family loaders.</li>
 * </ul>
 * On every loader, vanilla behavior is preserved by default, so
 * overriding an {@code elysium*} method is purely additive.</li>
 * Furthermore it may be safer to do so on Asphodel in some cases where the vanilla
 * implementation of some methods may differ slightly across versions.
 */
public interface IElysiumItem {

    private Item self() {
        return (Item) this;
    }

    /**
     * Called when a player attempts to drop the item into the world, returning false from this will prevent the item
     * from being removed from the players inventory and spawning in the world
     * <br>
     * NOTE: There was a client-side desync issue with the original Forge/Neo implementation that Elysium fixes,
     * attempting to drop an item with the result of this method being false did not prevent it from disappearing on the client screen.
     * As a side effect of this fix, this method is executed on the client side and server side as well, as opposed to only the latter.
     * <br>
     * <li>Original Analog: {@code ItemStack.onDroppedByPlayer}
     * <li>Purpose: Elysium expanded Forge and NeoForge extension parity.
     *
     * @param stack the item stack, before the item is removed
     * @param player the player that dropped the item
     * @return true if the item must be dropped into the world
     */
    default boolean elysiumOnDroppedByPlayer(ItemStack stack, Player player) {
        return true;
    }

    // TODO
    default Component elysiumGetHighlightTip(ItemStack item, Component displayName) {
        return displayName;
    }

    // TODO
    default InteractionResult elysiumOnItemUseFirst(ItemStack stack, UseOnContext context) {
        return InteractionResult.PASS;
    }

    /**
     * Defines whether Piglins can barter an item in exchange when admiring it.
     * <br>
     * NOTE: This method does not make Piglins pathfind to this item, nor play the admiring pose
     * when they're holding it unless specified in the {@code minecraft:piglin_loved} item tag.
     * <br>
     * <li>Original Analog: {@code ItemStack.isPiglinCurrency}
     * <li>Purpose: Forge and NeoForge extension parity.
     *
     * @param stack the current item stack
     * @return If this item can be used as a bartering currency for Piglins
     */
    default boolean elysiumIsPiglinCurrency(ItemStack stack) {
        return stack.getItem() == PiglinAi.BARTERING_ITEM;
    }

    // TODO
    default boolean elysiumMakesPiglinsNeutral(ItemStack stack, LivingEntity wearer) {
        return stack.getItem() instanceof ArmorItem && ((ArmorItem) stack.getItem()).getMaterial() == ArmorMaterials.GOLD;
    }

    // TODO - this one is a bitch
//    default boolean elysiumIsRepairable(ItemStack stack) {
//        return canRepair && isDamageable(stack);
//    }

    // TODO
    default float elysiumGetXpRepairRatio(ItemStack stack) {
        return 1f;
    }

    // TODO
    default void elysiumOnStopUsing(ItemStack stack, LivingEntity entity, int count) {}

    // TODO
    default boolean elysiumOnLeftClickEntity(ItemStack stack, Player player, Entity entity) {
        return false;
    }

    // TODO
    default ItemStack elysiumGetCraftingRemainingItem(ItemStack itemStack) {
        if (!elysiumHasCraftingRemainingItem(itemStack)) {
            return ItemStack.EMPTY;
        }
        return new ItemStack(self().getCraftingRemainingItem());
    }

    // TODO
    default boolean elysiumHasCraftingRemainingItem(ItemStack stack) {
        return self().hasCraftingRemainingItem();
    }

    // TODO
    default int elysiumGetEntityLifespan(ItemStack itemStack, Level level) {
        return 6000;
    }

    // TODO
    default boolean elysiumHasCustomEntity(ItemStack stack) {
        return false;
    }

    // TODO
    default Entity elysiumCreateEntity(Level level, Entity location, ItemStack stack) {
        return null;
    }

    // TODO
    default boolean elysiumOnEntityItemUpdate(ItemStack stack, ItemEntity entity) {
        return false;
    }

    // TODO
    default boolean elysiumDoesSneakBypassUse(ItemStack stack, net.minecraft.world.level.LevelReader level, BlockPos pos, Player player) {
        return false;
    }

    // TODO
    default boolean elysiumCanEquip(ItemStack stack, EquipmentSlot armorType, LivingEntity entity) {
        return entity.getEquipmentSlotForItem(stack) == armorType;
    }

    // TODO
    default EquipmentSlot elysiumGetEquipmentSlot(ItemStack stack) {
        return null;
    }

    // TODO
    default boolean elysiumIsBookEnchantable(ItemStack stack, ItemStack book) {
        return true;
    }

    // TODO - this one is going to be tricky
//    @Nullable
//    default ResourceLocation elysiumGetArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, ArmorMaterial.Layer layer, boolean innerModel) {
//        return null;
//    }

    // TODO
    default boolean elysiumOnEntitySwing(ItemStack stack, LivingEntity entity, InteractionHand hand) {
        return false;
    }
}