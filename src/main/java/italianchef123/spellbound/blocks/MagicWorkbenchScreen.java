package italianchef123.spellbound.blocks;

import com.mojang.blaze3d.systems.RenderSystem;
import italianchef123.spellbound.Spellbound;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class MagicWorkbenchScreen extends HandledScreen<MagicWorkbenchScreenHandler> {
    private static final Identifier TEXTURE = Identifier.of(Spellbound.MOD_ID, "textures/gui/magic_workbench_gui.png");

    public MagicWorkbenchScreen(MagicWorkbenchScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
        assert client != null;
        RenderSystem.setShaderTexture(0, client.getTextureManager().getTexture(TEXTURE).getGlTexture());

        int x = (width - backgroundWidth) / 2;
        int y = (height - backgroundHeight) / 2;

        context.drawTexture(RenderLayer::getGuiTextured ,TEXTURE, x, y, 0, 0, backgroundWidth, backgroundHeight, 256, 256);
    }

    @Override
    protected void init() {
        super.init();
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);
        drawMouseoverTooltip(context, mouseX, mouseY);
    }
}



