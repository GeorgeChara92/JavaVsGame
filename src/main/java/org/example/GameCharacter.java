package org.example;

public class GameCharacter {

    private IAttack attack;
    private String name;
    private int maxHealth;
    private int currentHealth;

    public GameCharacter(IAttack attack, String name, int maxHealth, int currentHealth) {
        this.attack = attack;
        this.name = name;
        this.maxHealth = maxHealth;
        this.currentHealth = currentHealth;
    }

    public void attack() {
        attack.perform();
    }

    public IAttack getAttack() {
        return attack;
    }

    public void setAttack(IAttack attack) {
        this.attack = attack;
    }

    public String getName() {
        return name;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getCurrentHealth() {
        return currentHealth;
    }

    public void setCurrentHealth(int currentHealth) {
        this.currentHealth = currentHealth;
    }
}
