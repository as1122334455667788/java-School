package javaapplication24;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JavaApplication24 extends JFrame {

    public JavaApplication24() {
        setTitle("School Management System");
        setSize(400, 350);
        setLocation(500, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel bPanel = new JPanel(new BorderLayout());
        add(bPanel);

        JLabel heading = new JLabel("School Management System", JLabel.CENTER);
        heading.setFont(new Font("SansSerif", Font.BOLD, 18));
        heading.setForeground(Color.red);
        bPanel.add(heading, BorderLayout.NORTH);

        JPanel btnPanel = new JPanel(new GridLayout(5, 1, 10, 10));
        bPanel.add(btnPanel, BorderLayout.CENTER);

        JButton studentBtn = new JButton("Manage Students");
        JButton teacherBtn = new JButton("Manage Teachers");
        JButton courseBtn = new JButton("Manage Courses");
        JButton enrollBtn = new JButton("Enroll Student");
        JButton showAllBtn = new JButton("Show All Data");

        btnPanel.add(studentBtn);
        btnPanel.add(teacherBtn);
        btnPanel.add(courseBtn);
        btnPanel.add(enrollBtn);
        btnPanel.add(showAllBtn);

        studentBtn.addActionListener(e -> {
            JTextField nameField = new JTextField();
            Object[] msg = {"Enter Student Name:", nameField};
            int opt = JOptionPane.showConfirmDialog(null, msg, "Add Student", JOptionPane.OK_CANCEL_OPTION);

            if (opt == JOptionPane.OK_OPTION) {
                String name = nameField.getText().trim();

                if (name.equals("")) {
                    JOptionPane.showMessageDialog(null, "Name cannot be empty!");
                    return;
                }

                if (!isValidName(name)) {
                    JOptionPane.showMessageDialog(null, "Only alphabets allowed!");
                    return;
                }

                try {
                    Connection conn = DatabaseConnection.getConnection();
                    String sql = "INSERT INTO students (name) VALUES (?)";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setString(1, name);
                    ps.executeUpdate();
                    ps.close();
                    JOptionPane.showMessageDialog(null, "Student Added Successfully!");
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, "DB Error: " + ex.getMessage());
                }
            }
        });

        teacherBtn.addActionListener(e -> {
            JTextField nameField = new JTextField();
            Object[] msg = {"Enter Teacher Name:", nameField};
            int opt = JOptionPane.showConfirmDialog(null, msg, "Add Teacher", JOptionPane.OK_CANCEL_OPTION);

            if (opt == JOptionPane.OK_OPTION) {
                String name = nameField.getText().trim();

                if (name.equals("")) {
                    JOptionPane.showMessageDialog(null, "Name cannot be empty!");
                    return;
                }

                if (!isValidName(name)) {
                    JOptionPane.showMessageDialog(null, "Only alphabets allowed!");
                    return;
                }

                try {
                    Connection conn = DatabaseConnection.getConnection();
                    String sql = "INSERT INTO teachers (name) VALUES (?)";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setString(1, name);
                    ps.executeUpdate();
                    ps.close();
                    JOptionPane.showMessageDialog(null, "Teacher Added Successfully!");
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, "DB Error: " + ex.getMessage());
                }
            }
        });
    }

    public boolean isValidName(String txt) {
        for (int i = 0; i < txt.length(); i++) {
            char ch = txt.charAt(i);
            if (!(Character.isLetter(ch) || ch == ' ')) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        new JavaApplication24();
    }
}