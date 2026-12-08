
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class User {

    private String username;
    private String email;
    private List<Media> purchaseMediaList;
    private List<Media> shoppingCart;

    public User(String username, String email) {
        this.username = username;
        this.email = email;
        this.purchaseMediaList = new ArrayList<>();
        this.shoppingCart = new ArrayList<>();
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Media> getPurchaseMediaList() {
        return purchaseMediaList;
    }

    public void setPurchaseMediaList(List<Media> purchaseMediaList) {
        this.purchaseMediaList = purchaseMediaList;
    }

    public List<Media> getShoppingCart() {
        return shoppingCart;
    }

    public void setShoppingCart(List<Media> shoppingCart) {
        this.shoppingCart = shoppingCart;
    }

    public void addToCart(Media media) {
        shoppingCart.add(media);
    }

    public void removeFromCart(Media media) {
        shoppingCart.remove(media);
    }

    public void addPurchasedMedia(Media media) {
        purchaseMediaList.add(media);
    }

    public void checkOut() {

        Iterator<Media> iterator = shoppingCart.iterator();

        while (iterator.hasNext()) {

            Media media = iterator.next();

            if (media instanceof Book) {

                Book book = (Book) media;

                if (book.getStock() > 0) {
                    book.purchase(this);
                    iterator.remove();
                } else {
                    System.out.println(
                            book.getTitle() + " is out of stock."
                    );
                }

            } else {

                addPurchasedMedia(media);
                iterator.remove();
            }
        }

        System.out.println("Checkout completed.");
    }
}
