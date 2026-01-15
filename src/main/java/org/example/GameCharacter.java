
package org.example;

import javax.persistence.*;
import java.util.List;

@Entity
public class GameCharacter {
    

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private int id;

    @Column (name = "character_name")
    private String name;


    @ManyToMany
    @JoinTable(
            name = "character_attacks",
            joinColumns = @JoinColumn(name = "gamecharacter_id"),
            inverseJoinColumns = @JoinColumn(name = "attack_id")  // Corrected here
    )
    private List<Attacks> attacks;

    @Column (name = "max_health")
    private int maxHealth;

    @Transient
    private int currentHealth;

    public GameCharacter(){}


    public GameCharacter(String name,IAttack attack, int maxHealth, int currentHealth) {
        this.attack = attack;
        this.maxHealth = maxHealth;
        this.currentHealth = currentHealth;
        this.name = name;
    }

    public GameCharacter(String name, int maxHealth, List<Attacks> attacks ){
        this.name = name;
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
        this.attacks = attacks;
    }

    public GameCharacter(String name, int maxHealth, int currentHealth) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.currentHealth = currentHealth;
    }

    public List<Attacks> getAttacks() {
        return attacks;
    }

    public void setAttacks(List<Attacks> attacks) {

        this.attacks = attacks;
    }
//
//    public void attack() {
//        attack.perform();
//    }
//
//    public IAttack getAttack() {
//        return attack;
//    }
//
//    public void setAttack(IAttack attack) {
//        this.attack = attack;
//    }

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

    @Override
    public String toString() {
        return "GameCharacter{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", attacks=" + attacks +
                ", maxHealth=" + maxHealth +
                ", currentHealth=" + currentHealth +
                '}';
    }
}
