package org.example.ejercicio3;

import org.example.ejercicio3.behaviors.Behavior;
import org.example.ejercicio3.behaviors.CastingBehavior;
import org.example.ejercicio3.behaviors.FlyingBehavior;
import org.example.ejercicio3.behaviors.MovementBehavior;

import java.util.List;

public class Character {
    List<Behavior> behaviors;

    public boolean hasBehavior(Class<? extends Behavior> behaviorClass) {
        for (Behavior behavior : behaviors) {
            if (behaviorClass.isInstance(behavior)) {
                return true;
            }
        }
        return false;
    }

    public Character(List<Behavior> behaviors) {
        this.behaviors = behaviors;
    }

    public List<Behavior> getBehaviors() {
        return behaviors;
    }

    public void setBehaviors(List<Behavior> behaviors) {
        this.behaviors = behaviors;
    }

    //Ejemplos de personajes:

    
    public static Character FlyingWizard = new Character(
            List.of(new CastingBehavior(List.of("Bola de fuego!")),
                    new FlyingBehavior())
    );

    public static Character MovingFlyingWizard = new Character(
            List.of(new CastingBehavior(List.of("Bola de fuego!")),
                    new FlyingBehavior(),
                    new MovementBehavior())
    );
}
