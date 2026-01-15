package org.example;

public class Bow implements IAttack {

    @Override
    public void perform() {
        System.out.println("You fire an arrow using your bow!");
    }
}
