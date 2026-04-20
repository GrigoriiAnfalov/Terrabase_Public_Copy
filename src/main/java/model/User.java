package model;

import java.util.ArrayList;

public class User {
    private String username;
    private String password;
    ArrayList<Character> characters;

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

    public void addCharacter(Character character){
        characters.add(character);
    }

}
