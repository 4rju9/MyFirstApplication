package cf.arjun.dev.myfirstapplication;

public class PokedexModel {

    private int image;
    private String name, category, type, weaknesses, description;

    public PokedexModel() {
    }

    public PokedexModel(int image, String name, String category, String type, String weaknesses, String description) {
        this.image = image;
        this.name = name;
        this.category = category;
        this.type = type;
        this.weaknesses = weaknesses;
        this.description = description;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getWeaknesses() {
        return weaknesses;
    }

    public void setWeaknesses(String weaknesses) {
        this.weaknesses = weaknesses;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

}
