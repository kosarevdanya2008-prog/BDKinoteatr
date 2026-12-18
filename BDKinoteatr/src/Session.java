import java.sql.Date;
import java.sql.Time;

public class Session {
    private int idSession;
    private String movieTitle;
    private String hallName;
    private Date sessionDate;
    private Time sessionTime;
    private double basePrice;

    public Session(int idSession, String movieTitle, String hallName, Date sessionDate, Time sessionTime, double basePrice) {
        this.idSession = idSession;
        this.movieTitle = movieTitle;
        this.hallName = hallName;
        this.sessionDate = sessionDate;
        this.sessionTime = sessionTime;
        this.basePrice = basePrice;
    }

    public int getIdSession() { return idSession; }
    public String getMovieTitle() { return movieTitle; }
    public String getHallName() { return hallName; }
    public Date getSessionDate() { return sessionDate; }
    public Time getSessionTime() { return sessionTime; }
    public double getBasePrice() { return basePrice; }
}
