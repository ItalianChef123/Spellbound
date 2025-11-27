package italianchef123.spellbound.Server;

import it.unimi.dsi.fastutil.ints.IntList;

public interface ManaAccessor {
    float getMana();
    void setMana(float mana);
    int getMaxMana();
    void setMaxMana(int maxMana);
    IntList getManaRegen();
    void setManaRegen(int manaRegenAmount, int manaRegenFrequency);
}
