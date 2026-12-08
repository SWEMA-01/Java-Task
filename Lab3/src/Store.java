
import java.util.ArrayList;
import java.util.List;

public class Store {

    private List<User> user;
    private List<Media> media;

    public Store() {
        user = new ArrayList<>();
        media = new ArrayList<>();
    }

    public List<User> getUser() {
        return user;
    }

    public void setUser(List<User> user) {
        this.user = user;
    }

    public List<Media> getMedia() {
        return media;
    }

    public void setMedia(List<Media> media) {
        this.media = media;
    }

    public void addUser(User u) {
        user.add(u);
    }

    public List<User> displayUsers() {
        return user;
    }

    public void addMedia(Media m) {
        media.add(m);
    }

    public List<Media> displayMedias() {
        List<Media> availableMedia = new ArrayList<>();

        for (Media m : media) {
            if (!(m instanceof Book) || ((Book) m).getStock() > 0) {
                availableMedia.add(m);
            }
        }

        return availableMedia;
    }

    public Book searchBook(String title) {
        for (Media m : media) {
            if (m instanceof Book &&
                    m.getTitle().equalsIgnoreCase(title)) {
                return (Book) m;
            }
        }

        return null;
    }
}
