import javax.swing.*;
import java.awt.event.*;

public class UserDashboard extends JFrame implements ActionListener {

    JLabel l;
    JButton uploadBtn, downloadBtn, logoutBtn;

    String username;

    UserDashboard(String username) {

        this.username = username;

        setTitle("User Dashboard");

        setLayout(null);

        l = new JLabel("Welcome " + username);
        l.setBounds(100,30,200,30);
        add(l);

        uploadBtn = new JButton("Upload File");
        uploadBtn.setBounds(100,80,180,35);
        uploadBtn.addActionListener(this);
        add(uploadBtn);

        downloadBtn = new JButton("Download File");
        downloadBtn.setBounds(100,130,180,35);
        downloadBtn.addActionListener(this);
        add(downloadBtn);

        logoutBtn = new JButton("Logout");
        logoutBtn.setBounds(100,180,180,35);
        logoutBtn.addActionListener(this);
        add(logoutBtn);

        setSize(420,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == uploadBtn) {

            new UploadFile(username);

        }

        else if (e.getSource() == downloadBtn) {

            new DownloadFile();

        }

        else if (e.getSource() == logoutBtn) {

            new Login();
            dispose();

        }

    }

    public static void main(String[] args) {

        new UserDashboard("Aleem");

    }
}