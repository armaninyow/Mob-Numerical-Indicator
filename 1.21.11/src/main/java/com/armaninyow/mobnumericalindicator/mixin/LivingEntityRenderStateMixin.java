package com.armaninyow.mobnumericalindicator.mixin;

import com.armaninyow.mobnumericalindicator.renderer.EntityRenderCache;
import com.armaninyow.mobnumericalindicator.renderer.RenderSnapshotHolder;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(LivingEntityRenderState.class)
public class LivingEntityRenderStateMixin implements RenderSnapshotHolder {

    @Unique
    private EntityRenderCache.Snapshot mobnumericalindicator$snapshot;

    @Override
    public EntityRenderCache.Snapshot mobnumericalindicator$getSnapshot() {
        return mobnumericalindicator$snapshot;
    }

    @Override
    public void mobnumericalindicator$setSnapshot(EntityRenderCache.Snapshot snapshot) {
        mobnumericalindicator$snapshot = snapshot;
    }
}
