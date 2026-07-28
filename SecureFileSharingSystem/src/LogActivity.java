import java.sql.Connection;
import java.sql.PreparedStatement;

public class LogActivity {

    public static void saveLog(String username, String activity) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO log_activity(username, activity) VALUES(?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, activity);

            ps.executeUpdate();

            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}