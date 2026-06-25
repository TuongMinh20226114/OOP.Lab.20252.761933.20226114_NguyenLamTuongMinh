package hust.soict.dsai.test.disc;

import hust.soict.dsai.aims.media.DigitalVideoDisc;

public class TestPassingParameter {

    public static void swap(
            DigitalVideoDisc o1,
            DigitalVideoDisc o2
    ) {

        DigitalVideoDisc temp = o1;
        o1 = o2;
        o2 = temp;
    }

    public static void main(String[] args) {

        DigitalVideoDisc dvd1 =
                new DigitalVideoDisc(
                        "Lion King",
                        "Animation",
                        "Roger Allers",
                        87,
                        19.95f
                );

        DigitalVideoDisc dvd2 =
                new DigitalVideoDisc(
                        "Star Wars",
                        "Science Fiction",
                        "George Lucas",
                        124,
                        24.95f
                );

        System.out.println("Before swap:");

        System.out.println(dvd1.getTitle());
        System.out.println(dvd2.getTitle());

        swap(dvd1, dvd2);

        System.out.println("After swap:");

        System.out.println(dvd1.getTitle());
        System.out.println(dvd2.getTitle());
    }
}