import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSetMetaData;

public class DBtest {

    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/blog", "root", "");
            Statement stmt = con.createStatement();

            stmt.execute("CREATE TABLE IF NOT EXISTS members (" + "id INT AUTO_INCREMENT PRIMARY KEY, " + "name VARCHAR(50), phone VARCHAR(20), age INT, amount INT, " + "timing VARCHAR(50), coach VARCHAR(50), gender VARCHAR(10), "  + "coach_id INT, finance_id INT)");

            stmt.execute("CREATE TABLE IF NOT EXISTS coaches ("+ "id INT AUTO_INCREMENT PRIMARY KEY, "+ "phone VARCHAR(20), age INT, address VARCHAR(50), gender VARCHAR(10))");

            stmt.execute("CREATE TABLE IF NOT EXISTS finance (" + "id INT AUTO_INCREMENT PRIMARY KEY, "+ "period VARCHAR(50), member VARCHAR(50), amount INT)");

            insertMember(stmt);
            insertCoach(stmt);
            insertFinance(stmt);

            updateMember(stmt, 0, "", "", 0, 0);

            deleteMember(stmt, 1);

            readTable(stmt, "members");
            readTable(stmt, "coaches");
            readTable(stmt, "finance");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void insertMember(Statement stmt) throws SQLException {
        String sql = "INSERT INTO members (name, phone, age, amount, timing, coach, gender, coach_id, finance_id) "
                   + "values ('', '', 0, 0, '', '', '', 0, 0)";
        stmt.executeUpdate(sql);
    }

    public static void insertCoach(Statement stmt) throws SQLException {
        String sql = "INSERT INTO coaches (phone, age, address, gender) "
                   + "values ('', 0, '', '')";
        stmt.executeUpdate(sql);
    }

    public static void insertFinance(Statement stmt) throws SQLException {
        String sql = "INSERT INTO finance (period, member, amount) "
                   + "values ('', '', 0)";
        stmt.executeUpdate(sql);
    }

    public static void updateMember(Statement stmt, int id, String name, String phone, int age, int amount) throws SQLException {
        String sql = "UPDATE members SET name='" + name + "', phone='" + phone + "', age=" + age + ", amount=" + amount + " WHERE id=" + id;
        stmt.executeUpdate(sql);
    }

    public static void deleteMember(Statement stmt, int id) throws SQLException {
        stmt.executeUpdate("DELETE FROM members WHERE id=" + id);
    }

    public static void readTable(Statement stmt, String tableName) throws SQLException {
        System.out.println("\n" + tableName.toUpperCase() + "");
        ResultSet rs = stmt.executeQuery("SELECT * FROM " + tableName);
        ResultSetMetaData meta = rs.getMetaData();
        int columns = meta.getColumnCount();

        while (rs.next()) {
            for (int i = 1; i <= columns; i++) {
                System.out.print(rs.getString(i) + " ");
            }
            System.out.println();
        }
    }
}