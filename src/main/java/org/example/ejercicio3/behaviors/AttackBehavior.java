package org.example.ejercicio3.behaviors;

public class AttackBehavior implements Behavior{
    int damage;

    public AttackBehavior(int damage) {
        this.damage = damage;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }
}
