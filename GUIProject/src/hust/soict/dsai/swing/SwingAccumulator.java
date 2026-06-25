package hust.soict.dsai.swing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SwingAccumulator extends JFrame implements ActionListener {
    private JTextField tfInput;
    private JTextField tfOutput;
    private int sum = 0;

    public SwingAccumulator() {
        setLayout(new FlowLayout());
        add(new JLabel("Enter an Integer:"));
        tfInput = new JTextField(10);
        add(tfInput);
        tfInput.addActionListener(this);

        add(new JLabel("The Accumulated Sum is:"));
        tfOutput = new JTextField(10);
        tfOutput.setEditable(false);
        add(tfOutput);

        setTitle("Swing Accumulator");
        setSize(350,120);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        sum += Integer.parseInt(tfInput.getText());
        tfOutput.setText(String.valueOf(sum));
        tfInput.setText("");
    }

    public static void main(String[] args) {
        new SwingAccumulator();
    }
}