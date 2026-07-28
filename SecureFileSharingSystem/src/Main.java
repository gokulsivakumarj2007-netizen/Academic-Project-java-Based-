import java.sql.Connection;

public class Main {

    public static void main(String[] args) {

        Connection con = DBConnection.getConnection();

        if (con != null) {
            System.out.println("Project Started Successfully!");
        } else {
            System.out.println("Database Connection Failed!");
        }

    }
}