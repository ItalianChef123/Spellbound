package italianchef123.spellbound.rendering;

import italianchef123.spellbound.Items.Wand;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

public class RenderCurrentSpell {
    public RenderCurrentSpell() {}

    public void renderCurrentSpell(DrawContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        assert client.player != null;
        if (client.player.getMainHandStack().getItem() instanceof Wand) {
            if (client.player.getMainHandStack().hasNbt() && client.player.getMainHandStack().getOrCreateNbt().contains("stored_spells")) {
                MutableText text = Text.literal(Wand.getSpells(client.player.getMainHandStack()).get(Wand.getIndex(client.player.getMainHandStack())).name);
                int scaledWidth = context.getScaledWindowWidth();
                int scaledHeight = context.getScaledWindowHeight();

                int i = client.textRenderer.getWidth(text);
                int j = (scaledWidth - i) / 2;
                int k = scaledHeight - 59;

                assert client.interactionManager != null;
                if (client.interactionManager.hasStatusBars()) {
                    k += 14;
                }

                context.fill(j - 2, k - 2, j + i + 2, k + 9 + 2, client.options.getTextBackgroundColor(0));
                context.drawTextWithShadow(client.textRenderer, text, j, k, 16777215);
            }
        }
    }
}
