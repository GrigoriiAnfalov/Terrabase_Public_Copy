package model;

import java.util.ArrayList;

public class User {
    private String username;
    private String password;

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

    public void addCharacter(Character character){
        characters.add(character);
    }

    public ArrayList<Character> getCharacters() {
        return characters;
    }

    public String[] getCharactersString(){
        String[] charactersStrings = new String[characters.size()];
        for(int i = 0; i < charactersStrings.length; i++){
            charactersStrings[i] = characters.get(i).toString();
        }

        return charactersStrings;
    }
}
