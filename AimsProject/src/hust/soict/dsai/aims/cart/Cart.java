package hust.soict.dsai.aims.cart;

import hust.soict.dsai.aims.media.Media;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Cart {

    private ArrayList<Media> itemsOrdered =
            new ArrayList<>();

    public void addMedia(Media media) {

        if (!itemsOrdered.contains(media)) {

            itemsOrdered.add(media);

            System.out.println("Added media");
        }
    }

    public void removeMedia(Media media) {

        if (itemsOrdered.contains(media)) {

            itemsOrdered.remove(media);

            System.out.println("Removed media");
        }
    }

    public float totalCost() {

        float total = 0;

        for (Media media : itemsOrdered) {
            total += media.getCost();
        }

        return total;
    }

    public void print() {

        System.out.println("***********************CART***********************");

        for (Media media : itemsOrdered) {
            System.out.println(media);
        }

        System.out.println("Total cost: " + totalCost());

        System.out.println("**************************************************");
    }

    public void sortByTitleCost(
            Comparator<Media> comparator) {

        Collections.sort(itemsOrdered, comparator);
    }
    public ArrayList<Media> getItemsOrdered() {
        return itemsOrdered;
    }
}