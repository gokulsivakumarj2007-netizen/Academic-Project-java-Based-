import javax.swing.*;
import java.awt.event.*;
import java.io.File;
import java.sql.*;

public class UploadFile extends JFrame implements ActionListener {

    JButton b1;
    JLabel l1;
    String username;


    UploadFile(String username) {

        this.username = username;

        setTitle("Upload File");

        setLayout(null);


        l1 = new JLabel("Select a file to upload");
        l1.setBounds(100,40,200,30);
        add(l1);


        b1 = new JButton("Choose File");
        b1.setBounds(120,100,150,35);
        b1.addActionListener(this);
        add(b1);


        setSize(400,250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

    }


    public void actionPerformed(ActionEvent e) {

        JFileChooser chooser = new JFileChooser();

        int result = chooser.showOpenDialog(this);


        if(result == JFileChooser.APPROVE_OPTION) {

            File file = chooser.getSelectedFile();


            try {

                Connection con = DBConnection.getConnection();


                String sql = "INSERT INTO files(username,filename,filepath) VALUES(?,?,?)";


                PreparedStatement ps = con.prepareStatement(sql);


                ps.setString(1, username);
                ps.setString(2, file.getName());
                ps.setString(3, file.getAbsolutePath());


                ps.executeUpdate();


                JOptionPane.showMessageDialog(this,
                        "File Uploaded Successfully");


                con.close();


            }
            catch(Exception ex) {

                ex.printStackTrace();

            }

        }

    }


    public static void main(String args[]) {

        new UploadFile("aleem");

    }
}