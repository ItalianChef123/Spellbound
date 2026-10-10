package italianchef123.spellbound.Spells;

public class Spells {
    public static void initialise() {
        SpellRegistry.register(new Fireball(25, "spellbound:fireball", "Fireball", 3));
        SpellRegistry.register(new Healing(25, "spellbound:healing", "Healing", 1));
        SpellRegistry.register(new SwiftStep(15, "spellbound:swift_step", "Swift Step", 1));
        SpellRegistry.register(new GraveDigger(50, "spellbound:grave_digger", "Grave Digger", 4));
        SpellRegistry.register(new FrostBreath(1, "spellbound:frost_breath", "Frost Breath", 2));
        SpellRegistry.register(new Telekinesis(30, "spellbound:telekinesis", "Telekinesis", 3));
        SpellRegistry.register(new FireBreath(1, "spellbound:fire_breath", "Fire Breath", 1));
        SpellRegistry.register(new Teleport(50, "spellbound:teleport", "Teleport", 5));
        SpellRegistry.register(new Extraction(5, "spellbound:extraction", "Extraction", 1));
        SpellRegistry.register(new Divinate(35, "spellbound:divinate", "Divinate", 3));
        SpellRegistry.register(new ArcaneBulwark(20, "spellbound:arcane_bulwark", "Arcane Bulwark", 4));
        SpellRegistry.register(new ChainLightning(30, "spellbound:chain_lightning", "Chain Lightning", 2));
    }
}
