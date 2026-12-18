import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HallDAO {
    public List<Hall> getAllHalls() {
        List<Hall> list = new ArrayList<>();
        String sql = "SELECT * FROM halls";

        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Hall(
                    rs.getInt("id_hall"),
                    rs.getString("hall_name"),
                    rs.getString("hall_type"),
                    rs.getInt("capacity")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
