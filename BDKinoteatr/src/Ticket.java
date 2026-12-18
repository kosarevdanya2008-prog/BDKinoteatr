import java.sql.Date;

public class Ticket {
    private int idTicket;
    private String movieTitle;
    private String cashierFam;
    private int rowNum;
    private int seatNum;
    private Date saleDate;
    private double finalPrice;

    public Ticket(int idTicket, String movieTitle, String cashierFam, int rowNum, int seatNum, Date saleDate, double finalPrice) {
        this.idTicket = idTicket;
        this.movieTitle = movieTitle;
        this.cashierFam = cashierFam;
        this.rowNum = rowNum;
        this.seatNum = seatNum;
        this.saleDate = saleDate;
        this.finalPrice = finalPrice;
    }

    public int getIdTicket() { return idTicket; }
    public String getMovieTitle() { return movieTitle; }
    public String getCashierFam() { return cashierFam; }
    public int getRowNum() { return rowNum; }
    public int getSeatNum() { return seatNum; }
    public Date getSaleDate() { return saleDate; }
    public double getFinalPrice() { return finalPrice; }
}
