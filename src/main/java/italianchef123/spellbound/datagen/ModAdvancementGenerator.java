package italianchef123.spellbound.datagen;

import italianchef123.spellbound.Spellbound;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancement.Advancement;
import net.minecraft.advancement.criterion.ImpossibleCriterion;
import net.minecraft.util.Identifier;

import java.util.function.Consumer;

public class ModAdvancementGenerator extends FabricAdvancementProvider {
    public ModAdvancementGenerator(FabricDataOutput dataGenerator) {
        super(dataGenerator);
    }

    @Override
    public void generateAdvancement(Consumer<Advancement> consumer) {
        generateSpellAdvancements("fireball", consumer);
        generateSpellAdvancements("fire_breath", consumer);
        generateSpellAdvancements("frost_breath", consumer);
        generateSpellAdvancements("grave_digger", consumer);
        generateSpellAdvancements("healing", consumer);
        generateSpellAdvancements("swift_step", consumer);
        generateSpellAdvancements("telekinesis", consumer);
        generateSpellAdvancements("extraction", consumer);
        generateSpellAdvancements("teleport", consumer);
        generateSpellAdvancements("divinate", consumer);
        generateSpellAdvancements("arcane_bulwark", consumer);
        generateSpellAdvancements("chain_lightning", consumer);
    }

    private void generateSpellUnlockAdvancement(String spellName, Consumer<Advancement> consumer) {
        Identifier id = new Identifier(Spellbound.MOD_ID, "unlock_" + spellName);

        Advancement advancement = Advancement.Builder.create()
            .criterion("unlock", new ImpossibleCriterion.Conditions())
            .build(id);

        consumer.accept(advancement);
    }

    private void generateSpellMasterAdvancement(String spellName, Consumer<Advancement> consumer) {
        Identifier id = new Identifier(Spellbound.MOD_ID, "master_" + spellName);

        Advancement advancement = Advancement.Builder.create()
            .criterion("master", new ImpossibleCriterion.Conditions())
            .build(id);

        consumer.accept(advancement);
    }

    private void generateSpellAdvancements(String spellName, Consumer<Advancement> consumer) {
        generateSpellUnlockAdvancement(spellName, consumer);
        generateSpellMasterAdvancement(spellName, consumer);
    }
}
