package org.example.ejercicio3.behaviors;

import java.util.List;

public class CastingBehavior implements Behavior{

    List<String> spells;

    public CastingBehavior(List<String> spells) {
        this.spells = spells;
    }

    public List<String> getSpells() {
        return spells;
    }

    public void setSpells(List<String> spells) {
        this.spells = spells;
    }
}
