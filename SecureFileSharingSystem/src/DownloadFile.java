import javax.swing.*;
import java.awt.event.*;
import java.io.*;
import java.nio.file.*;
import java.sql.*;

public class DownloadFile extends JFrame implements ActionListener {

    JComboBox<String> fileList;
    JButton downloadBtn;

    String[] paths = new String[100];

    DownloadFile() {

        setTitle("Download Files");

        setLayout(null);

        JLabel l1 = new JLabel("Select File");
        l1.setBounds(40,40,100,30);
        add(l1);

        fileList = new JComboBox<>();
        fileList.setBounds(140,40,200,30);
        add(fileList);

        downloadBtn = new JButton("Download");
        downloadBtn.setBounds(120,100,120,35);
        downloadBtn.addActionListener(this);
        add(downloadBtn);

        loadFiles();

        setSize(420,220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    void loadFiles() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM files";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            int i = 0;

            while(rs.next()) {

                fileList.addItem(rs.getString("filename"));
                paths[i] = rs.getString("filepath");
                i++;

            }

            rs.close();
            ps.close();
            con.close();

        }
        catch(Exception e) {

            e.printStackTrace();

        }

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        int index = fileList.getSelectedIndex();

        if(index == -1) {

            JOptionPane.showMessageDialog(this,"No file selected.");
            return;

        }

        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File(fileList.getSelectedItem().toString()));

        int result = chooser.showSaveDialog(this);

        if(result == JFileChooser.APPROVE_OPTION) {

            try {

                Files.copy(
                        Paths.get(paths[index]),
                        chooser.getSelectedFile().toPath(),
                        StandardCopyOption.REPLACE_EXISTING
                );

                JOptionPane.showMessageDialog(this,
                        "File Downloaded Successfully");

            }
            catch(Exception ex) {

                ex.printStackTrace();
                JOptionPane.showMessageDialog(this,
                        "Download Failed");

            }

        }

    }

    public static void main(String args[]) {

        new DownloadFile();

    }

}