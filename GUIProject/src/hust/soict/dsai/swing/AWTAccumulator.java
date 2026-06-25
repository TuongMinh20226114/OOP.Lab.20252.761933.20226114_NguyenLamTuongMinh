package hust.soict.dsai.swing;

import java.awt.*;
import java.awt.event.*;

public class AWTAccumulator extends Frame implements ActionListener {
    private TextField tfInput;
    private TextField tfOutput;
    private int sum = 0;

    public AWTAccumulator() {
        setLayout(new FlowLayout());
        add(new Label("Enter an Integer:"));
        tfInput = new TextField(10);
        add(tfInput);
        tfInput.addActionListener(this);

        add(new Label("The Accumulated Sum is:"));
        tfOutput = new TextField(10);
        tfOutput.setEditable(false);
        add(tfOutput);

        setTitle("AWT Accumulator");
        setSize(350,120);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        sum += Integer.parseInt(tfInput.getText());
        tfOutput.setText(String.valueOf(sum));
        tfInput.setText("");
    }

    public static void main(String[] args) {
        new AWTAccumulator();
    }
}