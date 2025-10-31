package italianchef123.spellbound.Spells;

public class Spells {
    public static void initialise() {
        SpellRegistry.register(new Fireball(25, "fireball", "Fireball", 3));
        SpellRegistry.register(new Healing(25, "healing", "Healing", 1));
        SpellRegistry.register(new SwiftStep(15, "swift_step", "Swift Step", 1));
        SpellRegistry.register(new GraveDigger(50, "grave_digger", "Grave Digger", 4));
        SpellRegistry.register(new FrostBreath(1, "frost_breath", "Frost Breath", 2));
        SpellRegistry.register(new Telekinesis(30, "telekinesis", "Telekinesis", 3));
        SpellRegistry.register(new FireBreath(1, "fire_breath", "Fire Breath", 1));
        SpellRegistry.register(new Teleport(1, "teleport", "Teleport", 1));
    }
}
