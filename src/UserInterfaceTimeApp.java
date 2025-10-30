/**
 * User Interface Time Application
 * This application creates a simple user interface that displays the current time.
 * It uses Swing to create the GUI components.
 * 
 * CSC372 - Module 3 Critical Thinking
 * Creating a User Interface
 * Clint Ledbetter
 * 25FD-CSC372-1: Programming II
 * Colorado State University Global 
 * Dr. Vanessa Cooper
 * October 26, 2025
 */

public class UserInterfaceTimeApp {

	public static void main(String[] args) {
		javax.swing.SwingUtilities.invokeLater(() -> {
			UserInterfaceTimePanel ui = new UserInterfaceTimePanel();
			ui.setVisible(true);
		});

	}

}