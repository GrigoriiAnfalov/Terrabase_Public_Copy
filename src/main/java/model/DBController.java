package model;

import java.sql.*;
import java.util.ArrayList;

public class DBController {
    private static DBController instance;
    private String dbUrl;
    private Connection conn = null;

    private DBController() {
        dbUrl = "jdbc:sqlite:" + System.getProperty("user.dir") + "/database/data.sqlite";
        try {
            conn = DriverManager.getConnection(dbUrl);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static DBController getInstance() throws SQLException {
        if (instance == null) {
            instance = new DBController();
        }
        return instance;
    }

    public void getUsers(ArrayList<User> arr) throws SQLException {
        //ArrayList<User> arr = new ArrayList<>();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM user");
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            //System.out.println("ID: " + rs.getString("username") + ", Password: " + rs.getString("password"));
            arr.add(new User(rs.getString("username"), rs.getString("password")));
        }
    }
}
