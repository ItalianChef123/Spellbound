package italianchef123.spellbound.util;

import italianchef123.spellbound.Items.ModItems;
import italianchef123.spellbound.Spells.Spell;
import italianchef123.spellbound.Spells.SpellRegistry;
import net.fabricmc.fabric.api.loot.v2.LootTableEvents;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.function.SetNbtLootFunction;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.Identifier;

import java.util.List;

public class ModLootTableModifiers {
    private static final Identifier WITCH_ID =
        new Identifier("minecraft", "entities/witch");
    private static final List<Spell> BASIC_SPELLS = List.of(
        SpellRegistry.get("spellbound:healing"),
        SpellRegistry.get("spellbound:swift_step"),
        SpellRegistry.get("spellbound:fire_breath")
    );


    public static void modifyLootTables() {
        LootTableEvents.MODIFY.register((resourceManager, lootManager, id, tableBuilder, source) -> {
            if (WITCH_ID.equals(id)) {
                for (Spell spell: BASIC_SPELLS) {
                    NbtCompound nbt = new NbtCompound();
                    nbt.putString("spellbound:stored_spell", spell.id);

                    LootPool.Builder poolBuilder = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1))
                        .conditionally(RandomChanceLootCondition.builder(0.2f))
                        .with(ItemEntry.builder(ModItems.SCROLL)
                            .apply(SetNbtLootFunction.builder(nbt)))
                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 1.0f)).build());

                    tableBuilder.pool(poolBuilder.build());
                }
            }
        });
    }
}
