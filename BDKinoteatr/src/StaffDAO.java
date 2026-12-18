import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StaffDAO {
    public List<Staff> getAllStaff() {
        List<Staff> list = new ArrayList<>();
        String sql = "SELECT * FROM staff";

        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Staff(
                    rs.getInt("id_staff"),
                    rs.getString("fam"),
                    rs.getString("name"),
                    rs.getString("otchestvo"),
                    rs.getString("position"),
                    rs.getString("phone")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
