import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class Register extends JFrame implements ActionListener {

    JLabel l1, l2;
    JTextField t1;
    JPasswordField t2;
    JButton b1;

    Register() {

        setTitle("User Registration");
        setLayout(null);

        l1 = new JLabel("Username");
        l1.setBounds(40,40,100,30);
        add(l1);

        t1 = new JTextField();
        t1.setBounds(150,40,170,30);
        add(t1);

        l2 = new JLabel("Password");
        l2.setBounds(40,90,100,30);
        add(l2);

        t2 = new JPasswordField();
        t2.setBounds(150,90,170,30);
        add(t2);

        b1 = new JButton("Register");
        b1.setBounds(120,150,120,35);
        b1.addActionListener(this);
        add(b1);

        setSize(400,280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String username = t1.getText().trim();
        String password = String.valueOf(t2.getPassword());

        if(username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,"Please enter all fields");
            return;
        }

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO users(username,password,role) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, "USER");

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,"Registration Successful!");

            t1.setText("");
            t2.setText("");

            con.close();

        } catch(Exception ex) {

            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, ex.getMessage());

        }

    }

    public static void main(String args[]) {
        new Register();
    }
}