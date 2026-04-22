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
        users.add(new User("User1", "1234"));
        DBController dbController = DBController.getInstance();
        dbController.getUsers(users);

        for(int i = 0; i < users.size(); i++){
            System.out.println(users.get(i).getUsername() + ", " + users.get(i).getPassword());
        }


        User idk = users.get(1);
        idk.addCharacter(new Character(0, idk.getUsername(), "char1", 0, 0, 0, 0, 0));
        idk.addCharacter(new Character(0, idk.getUsername(), "char2", 0, 0, 0, 0, 0));
        idk.addCharacter(new Character(0, idk.getUsername(), "char3", 0, 0, 0, 0, 0));

        idk = users.get(0);
        idk.addCharacter(new Character(0, idk.getUsername(), "admin1", 0, 0, 0, 0, 0));
        idk.addCharacter(new Character(0, idk.getUsername(), "admin2", 0, 0, 0, 0, 0));
        idk.addCharacter(new Character(0, idk.getUsername(), "admin3", 0, 0, 0, 0, 0));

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
