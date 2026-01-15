package org.example;

public class InvalidCharacterException extends Exception {

    public InvalidCharacterException(int choice) {
        super("Invalid character selection: " + choice + ". Please choose 1-3.");
    }
}
