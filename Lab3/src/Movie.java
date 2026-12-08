
import java.util.ArrayList;
import java.util.List;

public class Movie extends Media {

    private int duration;
    private List<Movie> movieCatalog;

    public Movie(String title, String auteur, String ISBN,
                 double price, int duration) {

        super(title, auteur, ISBN, price);
        this.duration = duration;
        this.movieCatalog = new ArrayList<>();
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public List<Movie> getMovieCatalog() {
        return movieCatalog;
    }

    public void setMovieCatalog(List<Movie> movieCatalog) {
        this.movieCatalog = movieCatalog;
    }

    public void watch(User user) {
        user.addPurchasedMedia(this);

        System.out.println(user.getUsername() +
                " is watching " + getTitle());
    }

    public List<Movie> recommendSimilarMovies() {

        List<Movie> similarMovies = new ArrayList<>();

        for (Movie movie : movieCatalog) {

            if (movie.getAuteur().equalsIgnoreCase(getAuteur())
                    && !movie.getTitle().equalsIgnoreCase(getTitle())) {

                similarMovies.add(movie);
            }
        }

        return similarMovies;
    }

    @Override
    public String getMediaType() {
        return duration >= 120 ? "Long Movie" : "Movie";
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Duration: " + duration +
                ", Type: " + getMediaType();
    }
}
