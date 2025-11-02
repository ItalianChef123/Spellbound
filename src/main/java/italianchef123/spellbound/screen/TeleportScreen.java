package italianchef123.spellbound.screen;

import italianchef123.spellbound.Server.TeleportRequestPacket;
import italianchef123.spellbound.Spellbound;
import italianchef123.spellbound.util.IEntityDataSaver;
import italianchef123.spellbound.util.PlayerTeleportData;
import italianchef123.spellbound.util.Waypoint;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TexturedButtonWidget;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;

import java.util.ArrayList;
import java.util.List;

public class TeleportScreen extends Screen {
    private final List<ButtonWidget> buttons = new ArrayList<>();
    private TexturedButtonWidget next;
    private TexturedButtonWidget previous;
    private static final int AREA_TOP = 40;
    private int page = 1;
    private int numOfPages;
    private static final Identifier ARROW_TEXTURE = new Identifier(Spellbound.MOD_ID, "textures/gui/arrow.png");
    private static final Identifier REVERSED_ARROW_TEXTURE = new Identifier(Spellbound.MOD_ID, "textures/gui/arrow_reversed.png");
    private final PlayerEntity player;

    public TeleportScreen(PlayerEntity player) {
        super(Text.literal("Teleport Menu"));
        this.player = player;
    }

    @Override
    protected void init() {
        super.init();
        buttons.clear();

        List<Waypoint> locations;
        if (player instanceof IEntityDataSaver saver) {
            locations = PlayerTeleportData.getTeleportLocations(saver); // Now returns Waypoint
        } else {
            locations = new ArrayList<>();
        }

        for (Waypoint waypoint : locations) {
            Vec3d pos = waypoint.pos();

            ButtonWidget button = ButtonWidget.builder(
                Text.literal(waypoint.name() + " (" + (int) pos.x + ", " + (int) pos.y + ", " + (int) pos.z + ")"),
                b -> {
                    System.out.println("Teleporting to " + waypoint.name() + " at " + pos);
                    TeleportRequestPacket.sendToServer(pos);
                }
            ).dimensions(this.width / 2 - 75, this.height + 30, 150, 20).build();

            buttons.add(button);
        }

        numOfPages = (int) Math.ceil((double) buttons.size() / 6);

        next = new TexturedButtonWidget(this.width - 40, this.height / 2, 20, 20, 0, 0, 20, ARROW_TEXTURE, 20, 20, b -> {});
        previous = new TexturedButtonWidget(20, this.height / 2, 20, 20, 0, 0, 20, REVERSED_ARROW_TEXTURE, 20, 20, b -> {});
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context);
        context.drawCenteredTextWithShadow(textRenderer, title, this.width / 2, 15, 0xFFFFFF);

        int startIndex = (page - 1) * 6;
        int endIndex = Math.min(startIndex + 6, buttons.size());
        int y = AREA_TOP;

        for (int i = 0; i < buttons.size(); i++) {
            ButtonWidget button = buttons.get(i);
            if (i < endIndex && i >= startIndex) {
                button.setY(y);
                button.render(context, mouseX, mouseY, delta);
                y += 25;
            } else {
                button.setY(this.height + 30);
            }
        }

        next.render(context, mouseX, mouseY, delta);
        previous.render(context, mouseX, mouseY, delta);

    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        for (ButtonWidget btn : buttons) {
            if (btn.mouseClicked(mouseX, mouseY, button)) return true;
        }

        if (page < numOfPages && next.mouseClicked(mouseX, mouseY, button)) {
            page++;
            return true;
        }

        if (page > 1 && previous.mouseClicked(mouseX, mouseY, button)) {
            page--;
            return true;
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
