public class Hall {
    private int idHall;
    private String hallName;
    private String hallType;
    private int capacity;

    public Hall(int idHall, String hallName, String hallType, int capacity) {
        this.idHall = idHall;
        this.hallName = hallName;
        this.hallType = hallType;
        this.capacity = capacity;
    }

    public int getIdHall() { return idHall; }
    public String getHallName() { return hallName; }
    public String getHallType() { return hallType; }
    public int getCapacity() { return capacity; }
}
