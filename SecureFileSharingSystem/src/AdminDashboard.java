import javax.swing.*;
import java.awt.event.*;

public class AdminDashboard extends JFrame implements ActionListener {

    JLabel l;
    JButton viewBtn, deleteBtn, logBtn, logoutBtn;

    AdminDashboard() {

        setTitle("Admin Dashboard");

        setLayout(null);

        l = new JLabel("Welcome Admin");
        l.setBounds(120,20,200,30);
        add(l);

        viewBtn = new JButton("View Files");
        viewBtn.setBounds(100,60,180,35);
        viewBtn.addActionListener(this);
        add(viewBtn);

        deleteBtn = new JButton("Delete File");
        deleteBtn.setBounds(100,110,180,35);
        deleteBtn.addActionListener(this);
        add(deleteBtn);

        logBtn = new JButton("View Activity");
        logBtn.setBounds(100,160,180,35);
        logBtn.addActionListener(this);
        add(logBtn);

        logoutBtn = new JButton("Logout");
        logoutBtn.setBounds(100,210,180,35);
        logoutBtn.addActionListener(this);
        add(logoutBtn);

        setSize(420,330);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == viewBtn) {

            new ViewFiles();

        }
        else if(e.getSource() == deleteBtn) {

            new DeleteFile();

        }
        else if(e.getSource() == logBtn) {

            new ViewLog();

        }
        else if(e.getSource() == logoutBtn) {

            new Login();
            dispose();

        }

    }

    public static void main(String[] args) {

        new AdminDashboard();

    }

}