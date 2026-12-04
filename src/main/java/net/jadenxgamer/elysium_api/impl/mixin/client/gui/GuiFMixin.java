package net.jadenxgamer.elysium_api.impl.mixin.client.gui;

import com.llamalad7.mixinextras.sugar.Local;
import net.jadenxgamer.elysium_api.api.core.extensions.IElysiumItem;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// asphodel::mixin -> loader=fabric -> env=client, file=elysium_api.fabric.mixins.json
@Mixin(Gui.class)
public abstract class GuiFMixin {

    // asphodel::patch -> version=1.20.1 -> id=p20
    // asphodel::patch -> version=1.21.1 -> id=p21

    @Shadow private ItemStack lastToolHighlight;
    @Unique private Component elysium$highlightTip;

    @Inject(
            method = "renderSelectedItemName",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Gui;getFont()Lnet/minecraft/client/gui/Font;")
    )
    private void elysium$renderSelectedItemName(GuiGraphics guiGraphics, CallbackInfo ci, @Local MutableComponent mutableComponent) {
        var eItem = (IElysiumItem) lastToolHighlight.getItem();
        elysium$highlightTip = eItem.elysiumGetHighlightTip(lastToolHighlight, mutableComponent);
    }

    @ModifyArg(
            method = "renderSelectedItemName",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Font;width(Lnet/minecraft/network/chat/FormattedText;)I"),
            index = 0
    )
    private FormattedText elysium$modifyHighlightWidth(FormattedText text) {
        return elysium$highlightTip;
    }

    // mass*p21 play
//    @ModifyArg(
//            method = "renderSelectedItemName",
//            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;drawStringWithBackdrop(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;IIII)I"),
//            index = 1
//    )
//    private Component elysium$modifyHighlightName(Component component) {
//        return elysium$highlightTip;
//    }
    // mass*p21 pause

    // mass*p20 play
//    @ModifyArg(
//            method = "renderSelectedItemName",
//            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;drawString(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;III)I"),
//            index = 1
//    )
//    private Component elysium$modifyHighlightName(Component component) {
//        return elysium$highlightTip;
//    }
    // mass*p20 pause
}