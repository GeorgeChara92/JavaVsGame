package org.example;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.util.*;


public class Main {

    public static void main(String[] args) {

        IAttack slash = new Slash();
        IAttack fireball = new Fireball();
        IAttack bow = new Bow();


        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("v1PersistentUnit");
        EntityManager em = factory.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();

        Attacks a1 = new Attacks(
                "You cast and throw a fireball!",
                "Fireball"
        );
        em.persist(a1);

        Attacks a2 = new Attacks(
                "You slash with your sword!",
                "Slash"
        );
        em.persist(a2);

        Attacks a3 = new Attacks(
                "You fire an arrow using your bow!",
                "Bow"
        );
        em.persist(a3);

        List<Attacks> knightAttacks = List.of(a2);
        List<Attacks> merlinAttacks = List.of(a1);
        List<Attacks> archerAttacks = List.of(a3);


        GameCharacter c1 = new GameCharacter(
                "Knight",100,knightAttacks
        );
        em.persist(c1);

        GameCharacter c2 = new GameCharacter(
                "Merlin",100,merlinAttacks
        );
        em.persist(c2);

        GameCharacter c3 = new GameCharacter(
                "Archer",100,archerAttacks
        );
        em.persist(c3);
        tx.commit();

        Scanner userInput = new Scanner(System.in);


        GameCharacter knight = new GameCharacter("Knight", slash, 100, 100);
        GameCharacter wizard = new GameCharacter("Merlin",fireball, 100, 100);
        GameCharacter archer = new GameCharacter("Archer",bow , 100, 100);

        GameCharacter player = null;

        System.out.println("+-------- CHARACTER SELECTION --------+");
        System.out.println("1. " + wizard.getName());
        System.out.println("2. " + knight.getName());
        System.out.println("3. " + archer.getName());

        while (player == null) {
            try {
                System.out.print("Select your player (1-3): ");
                int choice = userInput.nextInt();
                player = selectCharacter(choice, wizard, knight, archer);

            } catch (InputMismatchException e) {
                System.out.println("Error! Please enter a number (1-3).");
                userInput.nextLine();
            } catch (InvalidCharacterException e) {
                System.out.println(e.getMessage());
            }
        }

        System.out.println("You selected: " + player.getName());

        try {
            System.out.println("Are you ready for battle? (1 = Yes, 2 = No)");
            int ready = userInput.nextInt();

            if (ready == 1) {
                startBattle(player);
            } else if (ready == 2) {
                System.out.println("Maybe next time!");
            } else {
                throw new InvalidBattleStateException("Invalid choice: " + ready);
            }

        } catch (InputMismatchException e) {
            System.out.println("Error! Invalid input. Exiting game.");
        } catch (CharacterDeadException e) {
            System.out.println("Battle Error: " + e.getMessage());
        } catch (InvalidBattleStateException e) {
            System.out.println("Battle Error: " + e.getMessage());
        } finally {
            userInput.close();
        }
    }

    private static GameCharacter selectCharacter(
            int choice,
            GameCharacter wizard,
            GameCharacter knight,
            GameCharacter archer
    ) throws InvalidCharacterException {

        switch (choice) {
            case 1:
                return wizard;
            case 2:
                return knight;
            case 3:
                return archer;
            default:
                throw new InvalidCharacterException(choice);
        }
    }

    public static void startBattle(GameCharacter player)
            throws CharacterDeadException {

        if (player.getCurrentHealth() <= 0) {
            throw new CharacterDeadException(player.getName());
        }

        System.out.println(player.getName() + " attacks!");
//        player.attack();
    }
}
