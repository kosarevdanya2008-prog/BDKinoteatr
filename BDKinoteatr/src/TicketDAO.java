import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketDAO {
    public List<Ticket> getAllTickets() {
        List<Ticket> list = new ArrayList<>();
        String sql = "SELECT t.id_ticket, m.title AS movie_title, st.fam AS cashier_fam, " +
                     "t.row_num, t.seat_num, t.sale_date, t.final_price " +
                     "FROM tickets t " +
                     "LEFT JOIN sessions s ON t.id_session = s.id_session " +
                     "LEFT JOIN movies m ON s.id_movie = m.id_movie " +
                     "LEFT JOIN staff st ON t.id_staff = st.id_staff";

        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Ticket(
                    rs.getInt("id_ticket"),
                    rs.getString("movie_title"),
                    rs.getString("cashier_fam"),
                    rs.getInt("row_num"),
                    rs.getInt("seat_num"),
                    rs.getDate("sale_date"),
                    rs.getDouble("final_price")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
