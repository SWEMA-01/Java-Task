
public class Book extends Media {

    private int stock;
    private Review[] review;

    public Book(String title, String auteur, String ISBN,
                double price, int stock, Review[] review) {

        super(title, auteur, ISBN, price);
        this.stock = stock;
        this.review = review;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public Review[] getReview() {
        return review;
    }

    public void setReview(Review[] review) {
        this.review = review;
    }

    public void addReview(Review r) {

        Review[] newReviews = new Review[review.length + 1];

        for (int i = 0; i < review.length; i++) {
            newReviews[i] = review[i];
        }

        newReviews[review.length] = r;
        review = newReviews;
    }

    public double getAverageRating() {

        if (review.length == 0) {
            return 0.0;
        }

        int sum = 0;

        for (int i = 0; i < review.length; i++) {
            sum += review[i].getRating();
        }

        return (double) sum / review.length;
    }

    public void purchase(User user) {

        if (stock > 0) {
            stock--;
            user.addPurchasedMedia(this);
        } else {
            System.out.println("Book is out of stock.");
        }
    }

    public boolean isBestseller() {
        return getAverageRating() >= 4.5;
    }

    public void restock(int amount) {

        if (amount > 0) {
            stock += amount;
        }
    }

    @Override
    public String getMediaType() {
        return isBestseller() ? "Bestseller Book" : "Book";
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Stock: " + stock +
                ", Type: " + getMediaType();
    }
}
