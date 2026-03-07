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
        generateSpellUnlockAdvancement("fireball", consumer);
        generateSpellUnlockAdvancement("fire_breath", consumer);
        generateSpellUnlockAdvancement("frost_breath", consumer);
        generateSpellUnlockAdvancement("grave_digger", consumer);
        generateSpellUnlockAdvancement("healing", consumer);
        generateSpellUnlockAdvancement("swift_step", consumer);
        generateSpellUnlockAdvancement("telekinesis", consumer);
        generateSpellUnlockAdvancement("extraction", consumer);
        generateSpellUnlockAdvancement("teleport", consumer);
        generateSpellUnlockAdvancement("divinate", consumer);
        generateSpellUnlockAdvancement("arcane_bulwark", consumer);
        generateSpellMasterAdvancement("fireball", consumer);
        generateSpellMasterAdvancement("fire_breath", consumer);
        generateSpellMasterAdvancement("frost_breath", consumer);
        generateSpellMasterAdvancement("grave_digger", consumer);
        generateSpellMasterAdvancement("healing", consumer);
        generateSpellMasterAdvancement("swift_step", consumer);
        generateSpellMasterAdvancement("telekinesis", consumer);
        generateSpellMasterAdvancement("teleport", consumer);
        generateSpellMasterAdvancement("extraction", consumer);
        generateSpellMasterAdvancement("divinate", consumer);
        generateSpellMasterAdvancement("arcane_bulwark", consumer);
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
}
