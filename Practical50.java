import java.sql.*;

class Practical50 {
    public static void main(String[] args) {
        try {
            Class.forName("oracle.jdbc.OracleDriver");

            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521/XEPDB1",
                "system", "my_password");

            String update = "UPDATE STUDENT SET MARKS = ? WHERE GRNO = ?";

            PreparedStatement ps1 = con.prepareStatement(update);

            ps1.setInt(1, 95);
            ps1.setInt(2, 02);

            int r1 = ps1.executeUpdate();

            System.out.println(r1 + " Record Updated");

            String delete = "DELETE FROM STUDENT WHERE GRNO = ?";

            PreparedStatement ps2 = con.prepareStatement(delete);

            ps2.setInt(1, 02);

            int r2 = ps2.executeUpdate();

            System.out.println(r2 + " Record Deleted");

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}