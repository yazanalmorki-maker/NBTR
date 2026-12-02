package net.nobacktrack.mixin;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// PingSync's class is not a Minecraft class, so no remapping is needed.
@Mixin(targets = "net.backtrack.mod.render.BacktrackRenderer", remap = false)
public class BacktrackRendererMixin {
    @Inject(method = "render", at = @At("HEAD"), cancellable = true, remap = false)
    private static void nobacktrack$cancelRender(WorldRenderContext context, CallbackInfo ci) {
        ci.cancel();
    }
}
