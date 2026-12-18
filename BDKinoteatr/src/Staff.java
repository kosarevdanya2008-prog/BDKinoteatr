public class Staff {
    private int idStaff;
    private String fam;
    private String name;
    private String otchestvo;
    private String position;
    private String phone;

    public Staff(int idStaff, String fam, String name, String otchestvo, String position, String phone) {
        this.idStaff = idStaff;
        this.fam = fam;
        this.name = name;
        this.otchestvo = otchestvo;
        this.position = position;
        this.phone = phone;
    }

    public int getIdStaff() { return idStaff; }
    public String getFam() { return fam; }
    public String getName() { return name; }
    public String getOtchestvo() { return otchestvo; }
    public String getPosition() { return position; }
    public String getPhone() { return phone; }
}
