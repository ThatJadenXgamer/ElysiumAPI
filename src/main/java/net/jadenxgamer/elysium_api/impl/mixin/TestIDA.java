package net.jadenxgamer.elysium_api.impl.mixin;

import net.jadenxgamer.elysium_api.ElysiumAPI;
import net.jadenxgamer.elysium_api.api.core.attachment.ElysiumAttachments;
import net.jadenxgamer.elysium_api.api.unification.ElysiumResourceLocation;
import net.jadenxgamer.elysium_api.mod.registry.ElysiumData;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BookItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;

import java.util.List;

// asphodel::mixin -> loader=* -> env=common, file=elysium_api.mixins.json
@Mixin(BookItem.class)
public abstract class TestIDA extends Item {

    // asphodel::patch -> version=1.20.1, id=p20
    // asphodel::patch -> version=1.21.1, id=p21

    public TestIDA(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        var stack = player.getItemInHand(usedHand);

        if (player.level().isClientSide()) {
            if (player.isShiftKeyDown()) {
                if (ElysiumAttachments.hasData(stack, ElysiumData.MY_DATA)) {
                    String text = "Data Attachment is: " + ElysiumAttachments.getData(stack, ElysiumData.MY_DATA);
                    player.displayClientMessage(Component.literal(text), true);
                } else player.displayClientMessage(Component.literal("No Data Attachment"), true);
            }
        } else if (!player.isShiftKeyDown())
            ElysiumAttachments.setData(stack, ElysiumData.MY_DATA, ElysiumResourceLocation.parse(
                    BuiltInRegistries.BLOCK.getKey(player.getBlockStateOn().getBlock()).toString()));

        return InteractionResultHolder.success(player.getItemInHand(usedHand));
    }

    // mass*p20 play
//    @Override
//    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltipComponents, TooltipFlag isAdvanced) {
//        if (ElysiumAttachments.hasData(stack, ElysiumData.MY_DATA)) {
//            String text = "Data Attachment is: " + ElysiumAttachments.getData(stack, ElysiumData.MY_DATA);
//            tooltipComponents.add(Component.literal(text).withStyle(ChatFormatting.GREEN));
//        }
//    }
    // mass*p20 pause

    // mass*p21 play
//    @Override
//    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
//        if (ElysiumAttachments.hasData(stack, ElysiumData.MY_DATA)) {
//            String text = "Data Attachment is: " + ElysiumAttachments.getData(stack, ElysiumData.MY_DATA);
//            tooltipComponents.add(Component.literal(text).withStyle(ChatFormatting.GREEN));
//        }
//    }
    // mass*p21 pause
}