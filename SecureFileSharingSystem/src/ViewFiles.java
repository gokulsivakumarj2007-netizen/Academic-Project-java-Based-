import javax.swing.*;
import java.sql.*;

public class ViewFiles extends JFrame {

    JTable table;

    ViewFiles() {

        setTitle("All Uploaded Files");

        String[] columns = {
                "ID",
                "Username",
                "Filename",
                "File Path"
        };

        String[][] data = new String[100][4];

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM files";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            int i = 0;

            while(rs.next()) {

                data[i][0] = rs.getString("id");
                data[i][1] = rs.getString("username");
                data[i][2] = rs.getString("filename");
                data[i][3] = rs.getString("filepath");

                i++;

            }

            rs.close();
            ps.close();
            con.close();

        }
        catch(Exception e) {

            e.printStackTrace();

        }

        table = new JTable(data, columns);

        JScrollPane sp = new JScrollPane(table);

        add(sp);

        setSize(700,350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);

    }

    public static void main(String args[]) {

        new ViewFiles();

    }

}