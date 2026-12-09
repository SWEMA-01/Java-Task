
public class Main {
    public static void main(String[] args) {

        Book book = new Book("Java", 100, "Ahmed");

        Movie movie = new Movie("Avatar", 200, "James");

        System.out.println("Book Name: " + book.getName());
        System.out.println("Book Price: " + book.getPrice());
        System.out.println("Book Discount: " + book.getDiscount());

        System.out.println("----------------");

        System.out.println("Movie Name: " + movie.getName());
        System.out.println("Movie Price: " + movie.getPrice());
        System.out.println("Movie Discount: " + movie.getDiscount());
    }
}