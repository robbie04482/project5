//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        Cinema cinema = new Cinema("max Cinema");
        Movie m1 = new Movie(148, "Inception", Movie.GENRE.SCI_FI);
        Movie m2 = new Movie(152, "The Dark Knight", Movie.GENRE.ACTION);
        Movie m3 = new Movie(103, "Home Alone");
        Movie m4 = new Movie(-20, "Mystery Film");
        cinema.addMovie(m1);
        cinema.addMovie(m2);
        cinema.addMovie(m3);
        cinema.addMovie(m4);
        cinema.printMovies();
        System.out.print("SCI-FI:");
        cinema.printMovies(Movie.GENRE.SCI_FI);
        System.out.print("avg duration:");
        System.out.println(cinema.getAverageDuration());
        Movie result =cinema.findMovie("Home Alone");
        if(result!=null){
            result.setDuration(190);
            System.out.println(result);
        }
        System.out.println("checking negative:");
        System.out.println(m4);
        m4.setDuration(-10);
        System.out.println(m4);
        System.out.println("checking changes");
        System.out.println(cinema.getMovies()[3]);
        m4.setDuration(10);
        System.out.println(cinema.getMovies()[3]);
//because the cinemas memory of the movies is the same of the movies
//  it was built like this for logic if a movie times changes it will also change in the cinema




    }
}