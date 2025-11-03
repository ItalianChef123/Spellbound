package italianchef123.spellbound.screen;

import italianchef123.spellbound.Server.TeleportDeleteC2SPacket;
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
    private TexturedButtonWidget delete;
    private static final int AREA_TOP = 40;
    private int page = 1;
    private int numOfPages;
    private static final Identifier ARROW_TEXTURE = new Identifier(Spellbound.MOD_ID, "textures/gui/arrow.png");
    private static final Identifier REVERSED_ARROW_TEXTURE = new Identifier(Spellbound.MOD_ID, "textures/gui/arrow_reversed.png");
    private static final Identifier HOVERED_ARROW_TEXTURE = new Identifier(Spellbound.MOD_ID, "textures/gui/hovered_arrow.png");
    private static final Identifier HOVERED_REVERSED_ARROW_TEXTURE = new Identifier(Spellbound.MOD_ID, "textures/gui/hovered_arrow_reversed.png");
    private static final Identifier DELETE_ICON = new Identifier(Spellbound.MOD_ID, "textures/gui/delete_icon.png");
    private static final Identifier ACTIVE_DELETE_ICON = new Identifier(Spellbound.MOD_ID, "textures/gui/delete_icon_active.png");
    private final PlayerEntity player;
    private boolean deleting = false;

    public TeleportScreen(PlayerEntity player) {
        super(Text.literal("Teleport Menu"));
        this.player = player;
    }

    @Override
    public void init() {
        super.init();
        buttons.clear();

        List<Waypoint> locations;
        if (player instanceof IEntityDataSaver saver) {
            locations = PlayerTeleportData.getTeleportLocations(saver, player.getWorld());
        } else {
            locations = new ArrayList<>();
        }

        for (Waypoint waypoint : locations) {
            Vec3d pos = waypoint.pos();

            ButtonWidget button = ButtonWidget.builder(
                Text.literal(waypoint.name() + " (" + (int) pos.x + ", " + (int) pos.y + ", " + (int) pos.z + ")"),
                b -> {
                    if (deleting) {
                        TeleportDeleteC2SPacket.sendToServer(waypoint.name());
                        this.init();
                    } else {
                        System.out.println("Teleporting to " + waypoint.name() + " at " + pos);
                        TeleportRequestPacket.sendToServer(pos);
                    }
                }
            ).dimensions(this.width / 2 - 75, this.height + 30, 150, 20).build();

            buttons.add(button);
        }

        numOfPages = (int) Math.ceil((double) buttons.size() / 6);

        next = new TexturedButtonWidget(this.width - 40, this.height / 2, 20, 20, 0, 0, 20, ARROW_TEXTURE, 20, 20, b -> {}) {
            @Override
            public void renderButton(DrawContext context, int mouseX, int mouseY, float delta) {
                Identifier texture = this.isHovered() && page < numOfPages ? HOVERED_ARROW_TEXTURE : ARROW_TEXTURE;
                context.drawTexture(texture, this.getX(), this.getY(), this.u, this.v, this.width, this.height, this.textureWidth, this.textureHeight);
            }
        };
        previous = new TexturedButtonWidget(20, this.height / 2, 20, 20, 0, 0, 20, REVERSED_ARROW_TEXTURE, 20, 20, b -> {}) {
            @Override
            public void renderButton(DrawContext context, int mouseX, int mouseY, float delta) {
                Identifier texture = this.isHovered() && page > 1 ? HOVERED_REVERSED_ARROW_TEXTURE : REVERSED_ARROW_TEXTURE;
                context.drawTexture(texture, this.getX(), this.getY(), this.u, this.v, this.width, this.height, this.textureWidth, this.textureHeight);
            }
        };
        delete = new TexturedButtonWidget(this.width - 40, 20, 20, 20, 0, 0, 20, DELETE_ICON, 20, 20, b -> {}) {
            @Override
            public void renderButton(DrawContext context, int mouseX, int mouseY, float delta) {
                Identifier texture = deleting ? ACTIVE_DELETE_ICON : DELETE_ICON;
                context.drawTexture(texture, this.getX(), this.getY(), this.u, this.v, this.width, this.height, this.textureWidth, this.textureHeight);
            }
        };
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
        delete.render(context, mouseX, mouseY, delta);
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

        if (delete.mouseClicked(mouseX, mouseY, button)) {
            deleting = !deleting;
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
