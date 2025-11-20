package italianchef123.spellbound.rendering;

import italianchef123.spellbound.Items.Scroll;
import italianchef123.spellbound.Items.Wand;
import italianchef123.spellbound.Spells.Spell;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

import java.util.List;

public class RenderCurrentSpell {
    public RenderCurrentSpell() {}

    public void renderCurrentSpell(DrawContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        assert client.player != null;
        ItemStack stack = client.player.getMainHandStack();
        if (stack.getItem() instanceof Wand || stack.getItem() instanceof Scroll) {
            if (stack.getItem() instanceof Wand) {
                MutableText text = null;
                if (stack.hasNbt() && stack.getOrCreateNbt().contains("stored_spells") && !Wand.getSpells(client.player.getMainHandStack()).isEmpty()) {
                    List<Spell> spells = Wand.getSpells(client.player.getMainHandStack());
                    if (spells.isEmpty()) {
                        return;
                    }

                    int index = Wand.getIndex(client.player.getMainHandStack());

                    if (index < 0) index = 0;
                    if (index >= spells.size()) {
                        index = spells.size() - 1;
                        Wand.setIndex(client.player.getMainHandStack(), index);
                    }

                    Spell spell = spells.get(index);
                    text = Text.literal(spell.name);
                } else if (stack.getItem() instanceof Scroll scroll) {
                    text = Text.literal(scroll.getStoredSpell(stack).name);
                }
                if (text == null) {
                    text = Text.literal("Empty");
                }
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
