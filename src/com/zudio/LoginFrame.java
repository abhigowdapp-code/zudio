package com.zudio;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

public class LoginFrame extends JFrame {

    public LoginFrame() {
        setTitle("ZUDIO LOGIN");
        setSize(350,200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3,2,10,10));

        JLabel lblUser = new JLabel("Username:");
        JTextField txtUser = new JTextField();
        JLabel lblPass = new JLabel("Password:");
        JPasswordField txtPass = new JPasswordField();

        JButton btnLogin = new JButton("Login");

        add(lblUser); add(txtUser);
        add(lblPass); add(txtPass);
        add(new JLabel()); add(btnLogin);

        // ----------- LOGIN BUTTON ACTION -----------
        btnLogin.addActionListener(e -> {
            String user = txtUser.getText().trim();
            String pass = new String(txtPass.getPassword()).trim();
            try {
                // Use PreparedStatement instead of createStatement
                String sql = "SELECT * FROM users WHERE username=? AND password=?";
                PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql);
                ps.setString(1, user);
                ps.setString(2, pass);

                ResultSet rs = ps.executeQuery();

                if(rs.next()){
                    JOptionPane.showMessageDialog(this,"Login Successful!");
                    new DashboardFrame().setVisible(true); // open dashboard
                    dispose(); // close login frame
                } else {
                    JOptionPane.showMessageDialog(this,"Invalid Credentials","Error",JOptionPane.ERROR_MESSAGE);
                }

                rs.close();
                ps.close();

            } catch(Exception ex){ 
                ex.printStackTrace(); 
            }
        });
    }
}