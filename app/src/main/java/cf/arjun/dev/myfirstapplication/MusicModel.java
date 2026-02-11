package cf.arjun.dev.myfirstapplication;

public class MusicModel {

    private String title;
    private int image;
    private int song;

    public MusicModel() {
    }

    public MusicModel(String title, int image, int song) {
        this.title = title;
        this.image = image;
        this.song = song;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }

    public int getSong() {
        return song;
    }

    public void setSong(int song) {
        this.song = song;
    }

}
