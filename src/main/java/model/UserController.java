package model;

import java.sql.SQLException;
import java.util.ArrayList;

public class UserController {
    private ArrayList<User> users;
    private User currentUser;

    private static UserController instance;

    private UserController() {
        users = new ArrayList<>();
    }

    public static UserController getInstance() throws SQLException{
        if (instance == null) {
            instance = new UserController();

            instance.loadUsers();
        }
        return instance;
    }

    public void loadUsers() throws SQLException {
        users.clear();
        users.add(new User("admin", "admin"));
        DBController dbController = DBController.getInstance();
        dbController.getUsers(users);

        for(int i = 0; i < users.size(); i++){
            System.out.println(users.get(i).getUsername() + ", " + users.get(i).getPassword());
        }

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

    public boolean ifUserExists(String username){
        for(User user: users){
            if(user.getUsername().equals(username)){
                return true;
            }
        }
        return false;
    }

    public void assignCurrentUser(User newUser){
        currentUser = newUser;
    }

    public User getCurrentUser(){
        return currentUser;
    }
}
