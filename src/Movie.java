public class Movie {
    enum GENRE{
        UNKNOWN,
        COMEDY,
        ACTION,
        SCI_FI,
        HORROR
    }
    private int duration=90;
    private String title;
    private final int id;
    private GENRE genre;
    private static int nextId=0;

    public Movie(int duration, String title, GENRE genre) {
        setDuration(duration);
        this.title = title;
        this.id = nextId++;
        this.genre = genre;
    }

    public Movie(int duration, String title) {
        setDuration(duration);
        this.title = title;
        this.id = nextId++;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        if(duration>0){
            this.duration = duration;
        }
    }

    public GENRE getGenre() {
        return genre;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "duration=" + duration +
                ", title='" + title + '\'' +
                ", id=" + id +
                ", genre=" + genre +
                '}';
    }
}
