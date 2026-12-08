
public class Novel extends Book {

    private String genre;

    public Novel(String title, String auteur, String ISBN,
                 double price, int stock, Review[] review,
                 String genre) {

        super(title, auteur, ISBN, price, stock, review);
        this.genre = genre;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public String getMediaType() {
        return isBestseller() ? "Bestseller Novel" : "Novel";
    }


    @Override
    public String toString() {
        return super.toString() +
                ", Genre: " + genre;
    }
}
