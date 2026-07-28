import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {

    JLabel l1, l2;
    JTextField t1;
    JPasswordField t2;
    JButton loginBtn, registerBtn;

    Login() {

        setTitle("Secure File Sharing System - Login");
        setLayout(null);

        l1 = new JLabel("Username");
        l1.setBounds(50, 40, 100, 30);
        add(l1);

        t1 = new JTextField();
        t1.setBounds(160, 40, 170, 30);
        add(t1);

        l2 = new JLabel("Password");
        l2.setBounds(50, 90, 100, 30);
        add(l2);

        t2 = new JPasswordField();
        t2.setBounds(160, 90, 170, 30);
        add(t2);

        loginBtn = new JButton("Login");
        loginBtn.setBounds(60, 160, 110, 35);
        loginBtn.addActionListener(this);
        add(loginBtn);

        registerBtn = new JButton("Register");
        registerBtn.setBounds(200, 160, 110, 35);
        registerBtn.addActionListener(this);
        add(registerBtn);

        setSize(420, 280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == registerBtn) {
            new Register();
            dispose();
            return;
        }

        String username = t1.getText().trim();
        String password = String.valueOf(t2.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter username and password.");
            return;
        }

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String role = rs.getString("role");

                JOptionPane.showMessageDialog(this, "Login Successful!");

                if (role.equalsIgnoreCase("ADMIN")) {
                    new AdminDashboard();
                } else {
                    new UserDashboard(username);
                }

                dispose();

            } else {

                JOptionPane.showMessageDialog(this, "Invalid Username or Password");

            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception ex) {

            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, ex.getMessage());

        }

    }

    public static void main(String[] args) {
        new Login();
    }
}