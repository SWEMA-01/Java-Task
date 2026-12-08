
public class Main {

    public static void main(String[] args) {

        User user1 = new User("Sara", "sara@gmail.com");
        User user2 = new User("Ahmed", "ahmed@gmail.com");
        User user3 = new User("Noura", "noura@gmail.com");

        Review[] bookReviews = {
                new Review("Sara", 5, "Excellent book"),
                new Review("Ahmed", 4, "Very useful")
        };

        Review[] novelReviews = {
                new Review("Sara", 4, "Nice story")
        };

        Review[] academicReviews = {
                new Review("Ahmed", 5, "Very informative")
        };

        Book book = new Book(
                "Java Programming", "John", "111",
                50.0, 10, bookReviews
        );

        Novel novel = new Novel(
                "Mystery Novel", "Ali", "222",
                35.0, 8, novelReviews, "Mystery"
        );

        AcademicBook academicBook = new AcademicBook(
                "Data Science", "Sara", "333",
                70.0, 5, academicReviews, "Computer Science"
        );

        Movie movie1 = new Movie(
                "Inception", "Christopher Nolan", "444",
                30.0, 148
        );

        Movie movie2 = new Movie(
                "Interstellar", "Christopher Nolan", "555",
                40.0, 169
        );

        Music music1 = new Music(
                "Song One", "Artist A", "666",
                15.0, "Artist A"
        );

        Music music2 = new Music(
                "Song Two", "Artist A", "777",
                8.0, "Artist A"
        );

        Store store = new Store();

        store.addUser(user1);
        store.addUser(user2);
        store.addUser(user3);

        store.addMedia(book);
        store.addMedia(novel);
        store.addMedia(academicBook);
        store.addMedia(movie1);
        store.addMedia(movie2);
        store.addMedia(music1);
        store.addMedia(music2);

        movie1.getMovieCatalog().add(movie2);
        music1.getMusicCatalog().add(music2);

        System.out.println("\n========== USERS ==========");

        for (User user : store.displayUsers()) {
            System.out.println(user.getUsername());
            System.out.println(user.getEmail());
            System.out.println("---------------------------");
        }

        book.addReview(
                new Review("Noura", 5, "Amazing")
        );

        System.out.println("\n========== AVAILABLE MEDIA ==========");

        for (Media media : store.displayMedias()) {
            System.out.println(media);
            System.out.println("---------------------------");
        }

        System.out.println("\n========== SEARCH BOOK ==========");

        Book searchedBook = store.searchBook("Java Programming");

        if (searchedBook != null) {
            System.out.println(searchedBook);
        } else {
            System.out.println("Book not found.");
        }

        System.out.println("\n========== BOOK REVIEWS ==========");

        System.out.println("Average Rating: " +
                book.getAverageRating());

        System.out.println("Is Bestseller: " +
                book.isBestseller());


        System.out.println("\n========== SHOPPING CART ==========");

        user1.addToCart(book);
        user1.addToCart(movie1);
        user1.addToCart(music1);

        user1.checkOut();

        System.out.println("\n========== PURCHASE BOOK ==========");

        System.out.println("Stock before purchase: " +
                book.getStock());

        book.purchase(user2);

        System.out.println("Stock after purchase: " +
                book.getStock());

        System.out.println("\n========== RESTOCK ==========");

        book.restock(5);

        System.out.println("Stock after restock: " +
                book.getStock());


        System.out.println("\n========== SIMILAR MOVIES ==========");

        for (Movie movie : movie1.recommendSimilarMovies()) {
            System.out.println(movie.getTitle());
        }


        System.out.println("\n========== MUSIC PLAYLIST ==========");

        for (Music music : music1.generatePlaylist()) {
            System.out.println(music.getTitle());
        }


        System.out.println("\n========== WATCH MOVIE ==========");

        movie1.watch(user2);


        System.out.println("\n========== LISTEN TO MUSIC ==========");

        music1.listen(user1);


        System.out.println("\n========== OUT OF STOCK TEST ==========");

        Book emptyBook = new Book(
                "Empty Book", "Unknown", "888",
                20.0, 0, new Review[0]
        );

        emptyBook.purchase(user3);


        System.out.println("\n========== END OF PROGRAM ==========");
    }
}
