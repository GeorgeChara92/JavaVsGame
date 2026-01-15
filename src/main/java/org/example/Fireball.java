package org.example;

public class Fireball implements IAttack {

    @Override
    public void perform() {
        System.out.println("You cast and throw a fireball!");
    }
}
