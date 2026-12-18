public class Movie {
    private int idMovie;
    private String title;
    private String genre;
    private int durationMin;
    private String ageRating;

    public Movie(int idMovie, String title, String genre, int durationMin, String ageRating) {
        this.idMovie = idMovie;
        this.title = title;
        this.genre = genre;
        this.durationMin = durationMin;
        this.ageRating = ageRating;
    }

    public int getIdMovie() { return idMovie; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public int getDurationMin() { return durationMin; }
    public String getAgeRating() { return ageRating; }
}
