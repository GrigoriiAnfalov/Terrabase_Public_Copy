package model;

import java.sql.SQLException;
import java.util.ArrayList;

/**
 * Controls user management including loading users, authentication, and tracking the current user session.
 */
public class UserController {
    private ArrayList<User> users;
    private User currentUser;

    private static UserController instance;

    /**
     * Private constructor initializes the user list.
     */
    private UserController() {
        users = new ArrayList<>();
    }

    /**
     * Returns the singleton instance of UserController.
     * Loads users from the database on first initialization.
     *
     * @return the singleton UserController instance
     * @throws SQLException if loading users from the database fails
     */
    public static UserController getInstance() throws SQLException{
        if (instance == null) {
            instance = new UserController();

            instance.loadUsers();
        }
        return instance;
    }

    /**
     * Loads all users from the database and adds a default admin user.
     *
     * @throws SQLException if database access fails
     */
    public void loadUsers() throws SQLException {
        users.clear();
        users.add(new User("admin", "admin"));
        DBController dbController = DBController.getInstance();
        dbController.getUsers(users);

        for(int i = 0; i < users.size(); i++){
            System.out.println(users.get(i).getUsername() + ", " + users.get(i).getPassword());
        }

    }

    /**
     * Finds a user matching the provided username and password.
     *
     * @param username the username to search for
     * @param password the password to match
     * @return the matching User object, or null if not found
     */
    public User findUser(String username, String password) {
        for(User user: users){
            if(user.getUsername().equals(username) && user.getPassword().equals(password)){
                return user;
            }
        }
        return null;
    }

    /**
     * Checks if a user exists with the given username and password.
     *
     * @param username the username to check
     * @param password the password to check
     * @return true if user exists, false otherwise
     */
    public  boolean isUserExists(String username, String password) {
        return findUser(username, password) != null;
    }

    /**
     * Checks if a username already exists in the system.
     *
     * @param username the username to check
     * @return true if the username exists, false otherwise
     */
    public boolean ifUserExists(String username){
        for(User user: users){
            if(user.getUsername().equals(username)){
                return true;
            }
        }
        return false;
    }

    /**
     * Sets the currently logged-in user.
     *
     * @param newUser the user to assign as current user
     */
    public void assignCurrentUser(User newUser){
        currentUser = newUser;
    }

    /**
     * Returns the currently logged-in user.
     *
     * @return current user
     */
    public User getCurrentUser(){
        return currentUser;
    }
}