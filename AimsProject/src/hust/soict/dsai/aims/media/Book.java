package hust.soict.dsai.aims.media;

import java.util.ArrayList;

public class Book extends Media {

    private ArrayList<String> authors =
            new ArrayList<>();

    public Book(String title,
                String category,
                float cost) {

        super(title, category, cost);
    }

    public void addAuthor(String authorName) {

        if (!authors.contains(authorName)) {
            authors.add(authorName);

            System.out.println("Author added");
        }
    }

    public void removeAuthor(String authorName) {

        if (authors.contains(authorName)) {
            authors.remove(authorName);

            System.out.println("Author removed");
        }
    }

    @Override
    public String toString() {
        return "Book - " + super.toString();
    }
}