/**
 * A Java Swing application that displays the current date and time,
 * allows saving logs to a file, changes background color to a random green hue,
 * and exits the application.
 * 
 * CSC372 - Module 3 Critical Thinking
 * Creating a User Interface
 * Clint Ledbetter
 * 25FD-CSC372-1: Programming II
 * Colorado State University Global 
 * Dr. Vanessa Cooper
 * October 26, 2025
 */
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

// Main class for the User Interface Time Panel
public class UserInterfaceTimePanel extends JFrame {
    private static final long serialVersionUID = 1L;
    private JTextArea textArea;
    private JPanel mainPanel;
    private Color initialGreenHue;
    
// Constructor to set up the UI components
    public UserInterfaceTimePanel() {
        setTitle("Date and Time Tracker");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set up the main panel and text area
        mainPanel = new JPanel(new BorderLayout());
        textArea = new JTextArea();
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        mainPanel.add(new JScrollPane(textArea), BorderLayout.CENTER);
        add(mainPanel);

        // Menu bar setup
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Options");

        JMenuItem showDateTimeItem = new JMenuItem("Show Date and Time");
        JMenuItem saveToFileItem = new JMenuItem("Save to log.txt");
        JMenuItem changeColorItem = new JMenuItem("Change Background Color");
        JMenuItem exitItem = new JMenuItem("Exit");

        menu.add(showDateTimeItem);
        menu.add(saveToFileItem);
        menu.add(changeColorItem);
        menu.add(exitItem);
        menuBar.add(menu);
        setJMenuBar(menuBar);

        // Generate initial green hue once per execution
        initialGreenHue = generateRandomGreenHue();

        // Menu item actions
        // Action to show current date and time
        showDateTimeItem.addActionListener(e -> {
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            textArea.append("Current Date and Time: " + now.format(formatter) + "\n");
        });

        // Action to save log to file
        saveToFileItem.addActionListener(e -> {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("log.txt", true))) {
                writer.write(textArea.getText());
                writer.newLine();
                JOptionPane.showMessageDialog(this, "Log saved to log.txt");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error saving to file: " + ex.getMessage());
            }
        });

        // Action to change background color to the initial green hue
        changeColorItem.addActionListener(e -> {
            getContentPane().setBackground(initialGreenHue);
            textArea.setBackground(initialGreenHue);
            textArea.setText("Background color changed to: " + colorToHex(initialGreenHue) + "\n");
        });

        exitItem.addActionListener(e -> System.exit(0));
    }

    // Method to generate a random green hue color
    private Color generateRandomGreenHue() {
        Random rand = new Random();
        float hue = 0.25f + rand.nextFloat() * 0.2f;
        return Color.getHSBColor(hue, 0.6f, 0.8f);
    }

    // Method to convert Color to Hex string
    private String colorToHex(Color color) {
        return "#" + Integer.toHexString(color.getRGB()).substring(2).toUpperCase();
    }
}