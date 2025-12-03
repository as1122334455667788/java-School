package javaapplication24;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {
        Connection conn = DatabaseConnection.getConnection();

        if (conn != null) {
            System.out.println("Connected Successfully!");

            try {
                String sql = "INSERT INTO students (name) VALUES (?)";
                PreparedStatement ps = conn.prepareStatement(sql);

                ps.setString(1, "Ali");
                ps.executeUpdate();

                ps.setString(1, "Sara");
                ps.executeUpdate();

                System.out.println("Students inserted successfully!");
                ps.close();

            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}