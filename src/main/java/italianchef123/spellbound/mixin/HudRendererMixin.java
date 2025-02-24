package italianchef123.spellbound.mixin;

import italianchef123.spellbound.rendering.RenderCurrentSpell;
import italianchef123.spellbound.rendering.ManaBarRenderer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class HudRendererMixin {
    @Inject(at = @At("HEAD"), method = "render")
    public void init(CallbackInfo info) {
        DrawContext drawContext = new DrawContext(MinecraftClient.getInstance(), MinecraftClient.getInstance().getBufferBuilders().getEntityVertexConsumers());
        ManaBarRenderer.render(drawContext);

        RenderCurrentSpell currentSpellRenderer = new RenderCurrentSpell();
        currentSpellRenderer.renderCurrentSpell(drawContext);
    }
}
