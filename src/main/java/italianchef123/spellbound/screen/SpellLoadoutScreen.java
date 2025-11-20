package italianchef123.spellbound.screen;

import italianchef123.spellbound.Items.Wand;
import italianchef123.spellbound.Spellbound;
import italianchef123.spellbound.Spells.Spell;
import italianchef123.spellbound.Server.ClientSpellData;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TexturedButtonWidget;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;

public class SpellLoadoutScreen extends Screen {
    private final PlayerEntity player;
    private List<Spell> loadedSpells;
    private final List<ButtonWidget> loadedSpellButtons = new ArrayList<>();
    private final List<ButtonWidget> masteredSpellButtons = new ArrayList<>();
    private int loadedPage = 1;
    private int masteredPage = 1;
    private static final int AREA_TOP = 40;
    private static final Identifier ARROW_TEXTURE = new Identifier(Spellbound.MOD_ID, "textures/gui/arrow.png");
    private static final Identifier REVERSED_ARROW_TEXTURE = new Identifier(Spellbound.MOD_ID, "textures/gui/arrow_reversed.png");
    private static final Identifier HOVERED_ARROW_TEXTURE = new Identifier(Spellbound.MOD_ID, "textures/gui/hovered_arrow.png");
    private static final Identifier HOVERED_REVERSED_ARROW_TEXTURE = new Identifier(Spellbound.MOD_ID, "textures/gui/hovered_arrow_reversed.png");
    private TexturedButtonWidget loadedNext;
    private TexturedButtonWidget loadedPrevious;
    private TexturedButtonWidget masteredNext;
    private TexturedButtonWidget masteredPrevious;
    private int loadedNumOfPages;
    private int masteredNumOfPages;

    public SpellLoadoutScreen(PlayerEntity player) {
        super(Text.literal("Loaded Spells"));
        this.player = player;
    }

    @Override
    public void init() {
        super.init();

        this.clearChildren();
        loadedSpellButtons.clear();
        masteredSpellButtons.clear();

        ItemStack stack = player.getMainHandStack();
        loadedSpells = new ArrayList<>(Wand.getSpells(stack));

        List<Spell> masteredSpells = new ArrayList<>(ClientSpellData.masteredSpells);

        for (Spell spell : loadedSpells) {
            ButtonWidget button = ButtonWidget.builder(
                Text.literal(spell.name),
                b -> {
                    loadedSpells.remove(spell);
                    Wand.setSpells(stack, loadedSpells);

                    int index = Wand.getIndex(stack);
                    if (index >= loadedSpells.size()) {
                        Wand.setIndex(stack, loadedSpells.isEmpty() ? 0 : loadedSpells.size() - 1);
                    }

                    this.init();
                }
            ).dimensions((int) (3 * this.width / 4.0 - 37.5), this.height + 30, 75, 20).build();

            loadedSpellButtons.add(button);
        }

        loadedNumOfPages = (int) Math.ceil((double) loadedSpellButtons.size() / 6);

        loadedNext = new TexturedButtonWidget(this.width - 40, this.height / 2, 20, 20, 0, 0, 20, ARROW_TEXTURE, 20, 20, b -> {}) {
            @Override
            public void renderButton(DrawContext context, int mouseX, int mouseY, float delta) {
                Identifier texture = this.isHovered() && loadedPage < loadedNumOfPages ? HOVERED_ARROW_TEXTURE : ARROW_TEXTURE;
                context.drawTexture(texture, this.getX(), this.getY(), this.u, this.v, this.width, this.height, this.textureWidth, this.textureHeight);
            }
        };
        loadedPrevious = new TexturedButtonWidget((this.width / 2) + 20, this.height / 2, 20, 20, 0, 0, 20, REVERSED_ARROW_TEXTURE, 20, 20, b -> {}) {
            @Override
            public void renderButton(DrawContext context, int mouseX, int mouseY, float delta) {
                Identifier texture = this.isHovered() && loadedPage > 1 ? HOVERED_REVERSED_ARROW_TEXTURE : REVERSED_ARROW_TEXTURE;
                context.drawTexture(texture, this.getX(), this.getY(), this.u, this.v, this.width, this.height, this.textureWidth, this.textureHeight);
            }
        };

        for (Spell spell : masteredSpells) {
            ButtonWidget button = ButtonWidget.builder(
                Text.literal(spell.name),
                b -> {
                    if (!loadedSpells.contains(spell)) {
                        if (stack.getItem() instanceof Wand wand) {
                            if (wand.numOfSlots > loadedSpells.size() && wand.powerLevel >= spell.powerLevel) {
                                loadedSpells.add(spell);
                                Wand.setSpells(stack, loadedSpells);

                                int index = Wand.getIndex(stack);
                                if (index >= loadedSpells.size()) {
                                    Wand.setIndex(stack, loadedSpells.isEmpty() ? 0 : loadedSpells.size() - 1);
                                }

                                this.init();
                            }
                        }
                    }
                }
            ).dimensions((int) (this.width / 4.0 - 37.5), this.height + 30, 75, 20).build();

            masteredSpellButtons.add(button);
        }

        masteredNumOfPages = (int) Math.ceil((double) masteredSpellButtons.size() / 6);

        masteredNext = new TexturedButtonWidget((this.width / 2) - 40, this.height / 2, 20, 20, 0, 0, 20, ARROW_TEXTURE, 20, 20, b -> {}) {
            @Override
            public void renderButton(DrawContext context, int mouseX, int mouseY, float delta) {
                Identifier texture = this.isHovered() && masteredPage < masteredNumOfPages ? HOVERED_ARROW_TEXTURE : ARROW_TEXTURE;
                context.drawTexture(texture, this.getX(), this.getY(), this.u, this.v, this.width, this.height, this.textureWidth, this.textureHeight);
            }
        };
        masteredPrevious = new TexturedButtonWidget(20, this.height / 2, 20, 20, 0, 0, 20, REVERSED_ARROW_TEXTURE, 20, 20, b -> {}) {
            @Override
            public void renderButton(DrawContext context, int mouseX, int mouseY, float delta) {
                Identifier texture = this.isHovered() && masteredPage > 1 ? HOVERED_REVERSED_ARROW_TEXTURE : REVERSED_ARROW_TEXTURE;
                context.drawTexture(texture, this.getX(), this.getY(), this.u, this.v, this.width, this.height, this.textureWidth, this.textureHeight);
            }
        };
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context);
        context.drawCenteredTextWithShadow(textRenderer, Text.translatable("spell_loadout_screen.title.mastered_spells"), this.width / 4, 20, 0xFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer, Text.translatable("spell_loadout_screen.title.loaded_spells"), this.width * 3 / 4, 20, 0xFFFFFF);
        if (player.getMainHandStack().getItem() instanceof Wand wand) context.drawCenteredTextWithShadow(textRenderer, (loadedSpells.size() + " / " + wand.numOfSlots), this.width * 3 / 4, this.height - 20, 0xFFFFFF);

        int startIndex = (loadedPage - 1) * 6;
        int endIndex = Math.min(startIndex + 6, loadedSpellButtons.size());
        int y = AREA_TOP;

        for (int i = 0; i < loadedSpellButtons.size(); i++) {
            ButtonWidget button = loadedSpellButtons.get(i);
            if (i < endIndex && i >= startIndex) {
                button.setY(y);
                button.render(context, mouseX, mouseY, delta);
                y += 25;
            } else {
                button.setY(this.height + 30);
            }
        }

        startIndex = (masteredPage - 1) * 6;
        endIndex = Math.min(startIndex + 6, masteredSpellButtons.size());
        y = AREA_TOP;

        for (int i = 0; i < masteredSpellButtons.size(); i++) {
            ButtonWidget button = masteredSpellButtons.get(i);
            if (i < endIndex && i >= startIndex) {
                button.setY(y);
                button.render(context, mouseX, mouseY, delta);
                y += 25;
            } else {
                button.setY(this.height + 30);
            }
        }

        loadedNext.render(context, mouseX, mouseY, delta);
        loadedPrevious.render(context, mouseX, mouseY, delta);
        masteredNext.render(context, mouseX, mouseY, delta);
        masteredPrevious.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        for (ButtonWidget btn : loadedSpellButtons) {
            if (btn.mouseClicked(mouseX, mouseY, button)) return true;
        }

        for (ButtonWidget btn : masteredSpellButtons) {
            if (btn.mouseClicked(mouseX, mouseY, button)) return true;
        }

        if (loadedPage < loadedNumOfPages && loadedNext.mouseClicked(mouseX, mouseY, button)) {
            loadedPage++;
            return true;
        }

        if (loadedPage > 1 && loadedPrevious.mouseClicked(mouseX, mouseY, button)) {
            loadedPage--;
            return true;
        }

        if (masteredPage < masteredNumOfPages && masteredNext.mouseClicked(mouseX, mouseY, button)) {
            masteredPage++;
            return true;
        }

        if (masteredPage > 1 && masteredPrevious.mouseClicked(mouseX, mouseY, button)) {
            masteredPage--;
            return true;
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
