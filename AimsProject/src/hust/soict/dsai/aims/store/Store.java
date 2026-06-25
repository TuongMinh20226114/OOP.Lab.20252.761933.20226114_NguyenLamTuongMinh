package hust.soict.dsai.aims.store;

import hust.soict.dsai.aims.media.Media;

import java.util.ArrayList;

public class Store {

    private ArrayList<Media> itemsInStore =
            new ArrayList<>();

    public void addMedia(Media media) {

        itemsInStore.add(media);

        System.out.println("Added to store");
    }

    public void removeMedia(Media media) {

        itemsInStore.remove(media);

        System.out.println("Removed from store");
    }

    public void print() {

        System.out.println("****************STORE****************");

        for (Media media : itemsInStore) {
            System.out.println(media);
        }

        System.out.println("*************************************");
    }
}