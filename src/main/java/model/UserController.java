package model;

import java.util.ArrayList;

public class UserController {
    private ArrayList<Character> characters;
    private ArrayList<User> users;
    private User currentUser;

    private static UserController instance;

    private UserController() {
        users = new ArrayList<>();
        characters = new ArrayList<>();

    }

    public static UserController getInstance() {
        if (instance == null) {
            instance = new UserController();
            instance.loadUsers();
        }
        return instance;
    }

    public void loadUsers(){
        users.clear();
        users.add(new User("admin", "admin"));
        users.add(new User("User1", "1234"));
    }

    public ArrayList<User> getUsersList() {
        return users;
    }

    public User findUser(String username, String password) {
        for(User user: users){
            if(user.getUsername().equals(username) && user.getPassword().equals(password)){
                return user;
            }
        }
        return null;
    }

    public  boolean isUserExists(String username, String password) {
        return findUser(username, password) != null;
    }

    public void assignCurrentUser(User newUser){
        currentUser = newUser;
    }

    public User getCurrentUser(){
        return currentUser;
    }
}
