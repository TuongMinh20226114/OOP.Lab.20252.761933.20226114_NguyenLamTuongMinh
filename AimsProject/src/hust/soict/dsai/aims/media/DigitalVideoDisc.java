package hust.soict.dsai.aims.media;

public class DigitalVideoDisc extends Disc
        implements Playable {

    public DigitalVideoDisc(String title,
                            String category,
                            String director,
                            int length,
                            float cost) {

        super(title, category, director, length, cost);
    }

    @Override
    public void play() {

        if (length <= 0) {
            System.out.println("ERROR: DVD length is non-positive!");
            return;
        }

        System.out.println("Playing DVD: " + title);
        System.out.println("DVD length: " + length);
    }

    @Override
    public String toString() {
        return "DVD - " + super.toString();
    }
}