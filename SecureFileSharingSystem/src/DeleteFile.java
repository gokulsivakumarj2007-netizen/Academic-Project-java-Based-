import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class DeleteFile extends JFrame implements ActionListener {

    JComboBox<String> fileList;
    JButton deleteBtn;

    int[] ids = new int[100];

    DeleteFile() {

        setTitle("Delete File");

        setLayout(null);

        JLabel l1 = new JLabel("Select File");
        l1.setBounds(40,40,100,30);
        add(l1);

        fileList = new JComboBox<>();
        fileList.setBounds(140,40,200,30);
        add(fileList);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(120,100,120,35);
        deleteBtn.addActionListener(this);
        add(deleteBtn);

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

                ids[i] = rs.getInt("id");

                fileList.addItem(rs.getString("filename"));

                i++;

            }

            rs.close();
            ps.close();
            con.close();

        } catch(Exception e) {

            e.printStackTrace();

        }

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        int index = fileList.getSelectedIndex();

        if(index == -1) {

            JOptionPane.showMessageDialog(this, "No file selected");

            return;

        }

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM files WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, ids[index]);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "File Deleted Successfully");

            ps.close();
            con.close();

            dispose();

            new DeleteFile();

        } catch(Exception ex) {

            ex.printStackTrace();

        }

    }

}