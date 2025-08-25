import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.io.FileWriter;

public class Main {
    // Method for obtaining a random shade of green
    public static Color getGreen(){
        int red = (int)(Math.random() * 100);
        int blue = (int)(Math.random() * 100);
        return new Color(red,200,blue);
    }
    public static void main(String[] args) {

        // Creating GUI and setting background
        JFrame fr = new JFrame("User Interface");
        fr.getContentPane().setBackground(getGreen()); // Using method to get initial random green
        fr.setSize(600,400);
        fr.setVisible(true);

        // Holder for the date
        JPanel dateHolder = new JPanel();
        dateHolder.setBounds(150,50,300,50);
        dateHolder.setBackground(Color.darkGray);
        dateHolder.setBorder(BorderFactory.createLineBorder(Color.white));
        fr.add(dateHolder);

        // Label for the date
        JLabel date = new JLabel();
        date.setHorizontalAlignment(SwingConstants.CENTER);
        date.setText("-");
        date.setForeground(Color.white);
        dateHolder.add(date);

        // Buttons
        JButton getDate = new JButton("Get Date & Time");
        getDate.setBounds(200,150,200,40);
        fr.add(getDate);
        JButton printDate = new JButton("Print Content");
        printDate.setBounds(200,200,200,40);
        fr.add(printDate);
        JButton newGreen = new JButton("New Shade of Green");
        newGreen.setBounds(200,250,200,40);
        fr.add(newGreen);
        JButton exit = new JButton("Exit Program");
        exit.setBounds(200,300,200,40);
        fr.add(exit);

        JPanel pan = new JPanel();
        pan.setVisible(false);
        fr.add(pan);

        // Button functionality

        getDate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.out.println("Fetching current date & time");
                try {
                    DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
                    LocalDateTime currentDate = LocalDateTime.now();
                    date.setText(dateFormat.format(currentDate));
                    System.out.println("Successfully obtained date & time");
                } catch(Exception x) {
                    System.out.println("Could not fetch date & time");
                }

            }
        });

        printDate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Using try catch statement for printing to file
                try {
                    // Creating a new text document in temp on the C drive
                    String currentDate = date.getText();
                    FileWriter file = new FileWriter("C:/Temp/log.txt");
                    file.write(currentDate);
                    file.close();
                    System.out.println("Printed content to C:/Temp/log.txt");
                } catch(Exception x) {
                    System.out.println("Error - Could not print date to file");
                    System.out.println(x);
                }
            }
        });

        newGreen.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Reusing method to get another random green
                fr.getContentPane().setBackground(getGreen());
            }
        });

        exit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Closing UI
                fr.dispatchEvent(new WindowEvent(fr, WindowEvent.WINDOW_CLOSING));
            }
        });
    }
}