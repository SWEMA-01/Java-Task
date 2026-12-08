
import java.util.ArrayList;
import java.util.List;

public class Music extends Media {

    private String artist;
    private List<Music> musicCatalog;

    public Music(String title, String auteur, String ISBN,
                 double price, String artist) {

        super(title, auteur, ISBN, price);
        this.artist = artist;
        this.musicCatalog = new ArrayList<>();
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public List<Music> getMusicCatalog() {
        return musicCatalog;
    }

    public void setMusicCatalog(List<Music> musicCatalog) {
        this.musicCatalog = musicCatalog;
    }

    public void listen(User user) {
        System.out.println(user.getUsername() +
                " is listening to " + getTitle());
    }

    public List<Music> generatePlaylist() {

        List<Music> playlist = new ArrayList<>();

        for (Music music : musicCatalog) {

            if (music.getArtist().equalsIgnoreCase(artist)
                    && !music.getTitle().equalsIgnoreCase(getTitle())) {

                playlist.add(music);
            }
        }

        return playlist;
    }

    @Override
    public String getMediaType() {
        return getPrice() >= 10 ? "Premium Music" : "Music";
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Artist: " + artist +
                ", Type: " + getMediaType();
    }
}
