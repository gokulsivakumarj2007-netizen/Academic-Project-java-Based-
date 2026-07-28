import javax.swing.*;
import java.sql.*;

public class ViewLog extends JFrame {

    JTable table;

    ViewLog() {

        setTitle("Activity Log");

        String[] columns = {
                "ID",
                "Username",
                "Activity",
                "Time"
        };

        String[][] data = new String[100][4];

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM log_activity";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            int i = 0;

            while (rs.next()) {

                data[i][0] = rs.getString("id");
                data[i][1] = rs.getString("username");
                data[i][2] = rs.getString("activity");
                data[i][3] = rs.getString("activity_time");

                i++;

            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        table = new JTable(data, columns);

        JScrollPane sp = new JScrollPane(table);

        add(sp);

        setSize(700, 350);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setVisible(true);

    }

    public static void main(String[] args) {

        new ViewLog();

    }

}