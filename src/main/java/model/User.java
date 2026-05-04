package model;

import java.util.ArrayList;

/**
 * Represents a user account that owns multiple characters.
 */
public class User {
    private String username;
    private String password;

    private Character currentCharacter = new Character(0, "test", "test", 0, 0,0,0,0);;

    private ArrayList<Character> characters;

    /**
     * Constructs a new User with a username and password.
     *
     * @param username the user's username
     * @param password the user's password
     */
    public User(String username, String password){
        this.username = username;
        this. password = password;
        characters = new ArrayList<>();
    }

    /**
     * Returns the user's password.
     *
     * @return password string
     */
    public String getPassword() {
        return password;
    }

    /**
     * Returns the user's username.
     *
     * @return username string
     */
    public String getUsername() {
        return username;
    }

    /**
     * Returns the list of characters owned by the user.
     *
     * @return list of characters
     */
    public ArrayList<Character> getCharacters() {
        return characters;
    }

    /**
     * Returns the currently selected character.
     *
     * @return current character
     */
    public Character getCurrentCharacter() {
        return currentCharacter;
    }

    /**
     * Sets the currently selected character for the user.
     *
     * @param currentCharacter the character to set as active
     */
    public void setCurrentCharacter(Character currentCharacter) {
        this.currentCharacter = currentCharacter;
    }
}