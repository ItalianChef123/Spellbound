package italianchef123.spellbound.Spells;

public class Spells {
    public static void initialise() {
        SpellRegistry.register(new Fireball(25, "Fireball", 3));
        SpellRegistry.register(new Healing(25, "Healing", 1));
        SpellRegistry.register(new SwiftStep(15, "Swift Step", 1));
        SpellRegistry.register(new GraveDigger(50, "Grave Digger", 4));
        SpellRegistry.register(new FrostBreath(1, "Frost Breath", 2));
        SpellRegistry.register(new Telekinesis(30, "Telekinesis", 3));
        SpellRegistry.register(new FireBreath(1, "Fire Breath", 1));
    }
}
