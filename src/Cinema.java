public class Cinema {
    private String name;
    private Movie[]movies=new Movie[2];
    private int count=0;

    public Cinema(String name) {
        this.name = name;
    }

    public Movie[] getMovies() {
        return movies;
    }

    public boolean addMovie(Movie movie){
        if(movie==null){
            System.out.println("movie is null");
            return false;
        }
        if(count==movies.length){
            Movie[]temp = new Movie[movies.length*2];
            for(int i=0;i<movies.length;i++){
                temp[i]=movies[i];
            }
            movies = temp;
        }
        movies[count++]= movie;
        return true;
    }
    public Movie findMovie(String title) {
        for (int i=0;i<count;i++){
            if(title.equalsIgnoreCase(movies[i].getTitle())){
                return movies[i];
            }
        }
        return null;
    }
    public void printMovies(){
        for (int i=0;i<count;i++){
            System.out.println(movies[i]);
        }
    }
    public void printMovies(Movie.GENRE genre){
        for (int i=0;i<count;i++){
            if(genre==movies[i].getGenre()){
                System.out.println(movies[i]);
            }
        }
    }
    public int getAverageDuration(){
        int sum=0;
        for (int i=0;i<count;i++){
           sum+= movies[i].getDuration();
        }
        return sum;
    }
}
