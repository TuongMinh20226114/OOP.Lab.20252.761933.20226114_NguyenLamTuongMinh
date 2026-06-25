package hust.soict.dsai.swing;

import javax.swing.*;
import java.awt.*;

public class NumberGrid extends JFrame {
    public NumberGrid() {
        setLayout(new GridLayout(4,3));
        for(int i=1;i<=12;i++) add(new JButton(String.valueOf(i)));
        setTitle("Number Grid");
        setSize(300,300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new NumberGrid();
    }
}