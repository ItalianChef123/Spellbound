package italianchef123.spellbound.Spells;

import java.util.HashMap;
import java.util.Map;

public class SpellRegistry {
    private static final Map<String, Spell> SPELLS = new HashMap<>();

    public static void register(Spell spell) {
        SPELLS.put(spell.id, spell);
    }

    public static Spell get(String id) {
        return SPELLS.get(id);
    }

    public static Map<String, Spell> getAllSpells() {
        return SPELLS;
    }
}
