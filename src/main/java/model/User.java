package model;

import java.util.ArrayList;

public class User {
    private String username;
    private String password;

    private Character currentCharacter = new Character(0, "test", "test", 0, 0,0,0,0);;

    private ArrayList<Character> characters;

    public User(String username, String password){
        this.username = username;
        this. password = password;
        characters = new ArrayList<>();
    }

    public String getPassword() {
        return password;
    }

    public String getUsername() {
        return username;
    }

    public ArrayList<Character> getCharacters() {
        return characters;
    }

    public Character getCurrentCharacter() {
        return currentCharacter;
    }

    public void setCurrentCharacter(Character currentCharacter) {
        this.currentCharacter = currentCharacter;
    }
}
