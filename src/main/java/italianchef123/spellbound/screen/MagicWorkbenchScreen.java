package italianchef123.spellbound.screen;

import com.mojang.blaze3d.systems.RenderSystem;
import italianchef123.spellbound.Spellbound;
import italianchef123.spellbound.screen.screenhandlers.MagicWorkbenchScreenHandler;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class MagicWorkbenchScreen extends HandledScreen<MagicWorkbenchScreenHandler> {
    private static final Identifier TEXTURE = new Identifier(Spellbound.MOD_ID, "textures/gui/magic_workbench_gui.png");

    public MagicWorkbenchScreen(MagicWorkbenchScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
    }

    @Override
    protected void drawForeground(DrawContext context, int mouseX, int mouseY) {
        context.drawText(this.textRenderer, this.title, this.titleX, this.titleY - 39, 0x404040, false);

        String inventoryText = "Inventory";
        int inventoryX = 8;
        int inventoryY = this.backgroundHeight - 133;
        context.drawText(this.textRenderer, inventoryText, inventoryX, inventoryY, 0x404040, false);
    }


    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        RenderSystem.setShader(GameRenderer::getPositionTexProgram);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setShaderTexture(0, TEXTURE);
        int x = (width - backgroundWidth) / 2;
        int y = (height - backgroundHeight) / 2;

        context.drawTexture(TEXTURE, x, y, 0, 0, backgroundWidth, backgroundHeight);
    }

    @Override
    protected void init() {
        super.init();
        this.backgroundWidth = 176;
        this.backgroundHeight = 248;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context);
        super.render(context, mouseX, mouseY, delta);
        drawMouseoverTooltip(context, mouseX, mouseY);
    }
}



