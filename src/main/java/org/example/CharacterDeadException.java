package org.example;

public class CharacterDeadException extends Exception {

    private final String characterName;

    public CharacterDeadException(String characterName) {
        super("Character " + characterName + " is dead.");
        this.characterName = characterName;
    }

    public String getCharacterName() {
        return characterName;
    }
}
