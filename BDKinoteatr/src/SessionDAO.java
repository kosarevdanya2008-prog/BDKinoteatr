import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SessionDAO {
    public List<Session> getAllSessions() {
        List<Session> list = new ArrayList<>();
        String sql = "SELECT s.id_session, m.title AS movie_title, h.hall_name, s.session_date, s.session_time, s.base_price " +
                     "FROM sessions s " +
                     "LEFT JOIN movies m ON s.id_movie = m.id_movie " +
                     "LEFT JOIN halls h ON s.id_hall = h.id_hall";

        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Session(
                    rs.getInt("id_session"),
                    rs.getString("movie_title"),
                    rs.getString("hall_name"),
                    rs.getDate("session_date"),
                    rs.getTime("session_time"),
                    rs.getDouble("base_price")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
