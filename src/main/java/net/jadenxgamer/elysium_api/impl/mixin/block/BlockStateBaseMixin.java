package net.jadenxgamer.elysium_api.impl.mixin.block;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.jadenxgamer.elysium_api.impl.core.datadriven.block.properties_transformer.BlockPropertiesTransformer;
import net.jadenxgamer.elysium_api.impl.core.datadriven.block.properties_transformer.BlockPropertiesTransformerHelper;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BlockBehaviour.BlockStateBase.class)
public abstract class BlockStateBaseMixin {

    @Shadow public abstract Block getBlock();

    @Shadow
    protected abstract BlockState asState();

    @ModifyReturnValue(method = "getDestroySpeed", at = @At("RETURN"))
    private float elysium_api$overrideDestroySpeed(float original) {
        BlockPropertiesTransformer transformer = BlockPropertiesTransformerHelper.getTransformer(getBlock());
        if (transformer != null && transformer.baseProperties().destroySpeed().isPresent()) {
            return transformer.baseProperties().destroySpeed().get();
        }
        return original;
    }

    @ModifyReturnValue(method = "canBeReplaced()Z", at = @At("RETURN"))
    private boolean elysium_api$overrideCanBeReplaced(boolean original) {
        BlockPropertiesTransformer transformer = BlockPropertiesTransformerHelper.getTransformer(getBlock());
        if (transformer != null && transformer.baseProperties().canBeReplaced().isPresent()) {
            return transformer.baseProperties().canBeReplaced().get();
        }
        return original;
    }

    @ModifyReturnValue(method = "getLightEmission", at = @At("RETURN"))
    private int elysium_api$overrideLightEmission(int original) {
        BlockPropertiesTransformer transformer = BlockPropertiesTransformerHelper.getTransformer(getBlock());
        if (transformer != null && transformer.conditionalProperties().lightEmission().isPresent()) {
            return transformer.conditionalProperties().lightEmission().get().getValue(asState());
        }
        return original;
    }

    @ModifyReturnValue(method = "canOcclude", at = @At("RETURN"))
    private boolean elysium_api$overrideCanOcclude(boolean original) {
        BlockPropertiesTransformer transformer = BlockPropertiesTransformerHelper.getTransformer(getBlock());
        if (transformer != null && transformer.baseProperties().canOcclude().isPresent()) {
            return transformer.baseProperties().canOcclude().get();
        }
        return original;
    }

    @ModifyReturnValue(method = "isAir", at = @At("RETURN"))
    private boolean elysium_api$overrideIsAir(boolean original) {
        BlockPropertiesTransformer transformer = BlockPropertiesTransformerHelper.getTransformer(getBlock());
        if (transformer != null && transformer.baseProperties().isAir().isPresent()) {
            return transformer.baseProperties().isAir().get();
        }
        return original;
    }

    @ModifyReturnValue(method = "ignitedByLava", at = @At("RETURN"))
    private boolean elysium_api$overrideIgnitedByLava(boolean original) {
        BlockPropertiesTransformer transformer = BlockPropertiesTransformerHelper.getTransformer(getBlock());
        if (transformer != null && transformer.baseProperties().ignitedByLava().isPresent()) {
            return transformer.baseProperties().ignitedByLava().get();
        }
        return original;
    }

    @ModifyReturnValue(method = "getPistonPushReaction", at = @At("RETURN"))
    private PushReaction elysium_api$overridePushReaction(PushReaction original) {
        BlockPropertiesTransformer transformer = BlockPropertiesTransformerHelper.getTransformer(getBlock());
        if (transformer != null && transformer.baseProperties().pushReaction().isPresent()) {
            return transformer.baseProperties().pushReaction().get().toPushReaction();
        }
        return original;
    }

    @ModifyReturnValue(method = "shouldSpawnTerrainParticles", at = @At("RETURN"))
    private boolean elysium_api$overrideSpawnTerrainParticles(boolean original) {
        BlockPropertiesTransformer transformer = BlockPropertiesTransformerHelper.getTransformer(getBlock());
        if (transformer != null && transformer.baseProperties().spawnTerrainParticles().isPresent()) {
            return transformer.baseProperties().spawnTerrainParticles().get();
        }
        return original;
    }

    @ModifyReturnValue(method = "requiresCorrectToolForDrops", at = @At("RETURN"))
    private boolean elysium_api$overrideRequiresCorrectTool(boolean original) {
        BlockPropertiesTransformer transformer = BlockPropertiesTransformerHelper.getTransformer(getBlock());
        if (transformer != null && transformer.baseProperties().requiresCorrectToolForDrops().isPresent()) {
            return transformer.baseProperties().requiresCorrectToolForDrops().get();
        }
        return original;
    }

    @ModifyReturnValue(method = "isRandomlyTicking", at = @At("RETURN"))
    private boolean elysium_api$overrideRandomTicking(boolean original) {
        BlockPropertiesTransformer transformer = BlockPropertiesTransformerHelper.getTransformer(getBlock());
        if (transformer != null && transformer.baseProperties().randomTicking().isPresent()) {
            return transformer.baseProperties().randomTicking().get();
        }
        return original;
    }

    @ModifyReturnValue(method = "isValidSpawn", at = @At("RETURN"))
    private boolean elysium_api$overrideIsValidSpawn(boolean original) {
        BlockPropertiesTransformer transformer = BlockPropertiesTransformerHelper.getTransformer(getBlock());
        if (transformer != null && transformer.conditionalProperties().isValidSpawn().isPresent()) {
            return transformer.conditionalProperties().isValidSpawn().get().getValue(asState());
        }
        return original;
    }

    @ModifyReturnValue(method = "isRedstoneConductor", at = @At("RETURN"))
    private boolean elysium_api$overrideIsRedstoneConductor(boolean original) {
        BlockPropertiesTransformer transformer = BlockPropertiesTransformerHelper.getTransformer(getBlock());
        if (transformer != null && transformer.conditionalProperties().isRedstoneConductor().isPresent()) {
            return transformer.conditionalProperties().isRedstoneConductor().get().getValue(asState());
        }
        return original;
    }

    @ModifyReturnValue(method = "isSuffocating", at = @At("RETURN"))
    private boolean elysium_api$overrideIsSuffocating(boolean original) {
        BlockPropertiesTransformer transformer = BlockPropertiesTransformerHelper.getTransformer(getBlock());
        if (transformer != null && transformer.conditionalProperties().isSuffocating().isPresent()) {
            return transformer.conditionalProperties().isSuffocating().get().getValue(asState());
        }
        return original;
    }

    @ModifyReturnValue(method = "isViewBlocking", at = @At("RETURN"))
    private boolean elysium_api$overrideIsViewBlocking(boolean original) {
        BlockPropertiesTransformer transformer = BlockPropertiesTransformerHelper.getTransformer(getBlock());
        if (transformer != null && transformer.conditionalProperties().isViewBlocking().isPresent()) {
            return transformer.conditionalProperties().isViewBlocking().get().getValue(asState());
        }
        return original;
    }

    @ModifyReturnValue(method = "hasPostProcess", at = @At("RETURN"))
    private boolean elysium_api$overrideHasPostProcess(boolean original) {
        BlockPropertiesTransformer transformer = BlockPropertiesTransformerHelper.getTransformer(getBlock());
        if (transformer != null && transformer.conditionalProperties().hasPostProcess().isPresent()) {
            return transformer.conditionalProperties().hasPostProcess().get().getValue(asState());
        }
        return original;
    }

    @ModifyReturnValue(method = "emissiveRendering", at = @At("RETURN"))
    private boolean elysium_api$overrideEmissiveRendering(boolean original) {
        BlockPropertiesTransformer transformer = BlockPropertiesTransformerHelper.getTransformer(getBlock());
        if (transformer != null && transformer.conditionalProperties().emissiveRendering().isPresent()) {
            return transformer.conditionalProperties().emissiveRendering().get().getValue(asState());
        }
        return original;
    }
}