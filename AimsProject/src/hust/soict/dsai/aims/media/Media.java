package hust.soict.dsai.aims.media;

public abstract class Media {
    private static int nbMedia = 0;

    protected int id;
    protected String title;
    protected String category;
    protected float cost;

    public Media(String title, String category, float cost) {
        this.id = ++nbMedia;
        this.title = title;
        this.category = category;
        this.cost = cost;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public float getCost() {
        return cost;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Media)) return false;

        Media other = (Media) obj;

        return this.title.equals(other.title);
    }

    @Override
    public String toString() {
        return id + ". " + title + " - " + category + " - " + cost + "$";
    }
}