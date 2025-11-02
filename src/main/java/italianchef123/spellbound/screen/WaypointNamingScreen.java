package italianchef123.spellbound.screen;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;

import java.awt.*;
import java.util.function.Consumer;

public class WaypointNamingScreen extends Screen {
    private final Consumer<String> onNameChosen;

    private TextFieldWidget nameField;

    public WaypointNamingScreen(PlayerEntity player, Consumer<String> onNameChosen) {
        super(Text.literal("Enter waypoint name"));
        this.onNameChosen = onNameChosen;
    }

    @Override
    protected void init() {
        super.init();
        nameField = new TextFieldWidget(textRenderer, this.width / 2 - 75, this.height / 2, 150, 20, Text.literal(""));
        addDrawableChild(nameField);

        ButtonWidget confirm = ButtonWidget.builder(Text.literal("Confirm"), b -> {
            String name = nameField.getText();
            onNameChosen.accept(name);
            this.close();
        }).dimensions(this.width / 2 - 75, this.height / 2 + 30, 60, 20).build();
        addDrawableChild(confirm);

        ButtonWidget cancel = ButtonWidget.builder(Text.literal("Cancel"), b -> this.close()).dimensions(this.width / 2 + 15, this.height / 2 + 30, 60, 20).build();
        addDrawableChild(cancel);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context);
        nameField.render(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
