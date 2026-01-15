package org.example;


import javax.persistence.*;
@Entity
public class Attacks implements IAttack {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name = "attack_id")
    private int id;

    @Column(name="attack_name")
    private String attackname;


    private String perform;

    public Attacks(String perform, String attackname) {
        this.perform = perform;
        this.attackname = attackname;
    }

    public void perform(){
        System.out.println(perform);
    }
}
