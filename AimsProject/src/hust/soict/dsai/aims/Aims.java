package hust.soict.dsai.aims;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.*;

public class Aims {

    public static void main(String[] args) {

        Cart cart = new Cart();

        DigitalVideoDisc dvd =
                new DigitalVideoDisc(
                        "The Lion King",
                        "Animation",
                        "Roger Allers",
                        87,
                        19.95f
                );

        Book book =
                new Book(
                        "Java Programming",
                        "Education",
                        15.5f
                );

        CompactDisc cd =
                new CompactDisc(
                        "Greatest Hits",
                        "Music",
                        "Unknown",
                        0,
                        20f,
                        "Artist A"
                );

        Track track1 =
                new Track(
                        "Track 1",
                        4
                );

        Track track2 =
                new Track(
                        "Track 2",
                        5
                );

        cd.addTrack(track1);
        cd.addTrack(track2);

        cart.addMedia(dvd);
        cart.addMedia(book);
        cart.addMedia(cd);

        cart.print();

        dvd.play();

        cd.play();

        cart.sortByTitleCost(
                new MediaComparatorByTitleCost()
        );

        System.out.println("\nAfter sorting:\n");

        cart.print();
    }
}