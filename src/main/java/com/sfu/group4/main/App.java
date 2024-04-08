package com.sfu.group4.main;
import javax.swing.JFrame;

/**
 * The main application class for "Gold Rush Escape," responsible for initializing the game window
 * and starting the game. It creates a JFrame, sets up the game panel, and displays the window,
 * effectively launching the game.
 */
public class App {
    /**
     * The main method serves as the entry point of the game application.
     * It creates and configures the game window, initializes the game panel, and starts the game loop.
     *
     * @param args Command line arguments (not used in this).
     */
    public static void main( String[] args ) throws Exception
    {
        // Create the main game window (JFrame) and set its basic properties
        JFrame window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);// Ensure the application exits when the window is closed
        window.setResizable(false);// Prevent resizing of the window
        window.setTitle("Gold Rush Escape"); // Set the title of the window

        // Initialize the main game panel, add it to the window, and configure the window
        GamePanel gamePanel = new GamePanel();
        window.add(gamePanel);// Add the game panel to the window
        window.pack();// Pack the window to fit the preferred size and layouts of its subcomponents
        window.setLocationRelativeTo(null);// Center the window on the screen
        window.setVisible(true); // Make the window visible to start the game

        // Start the game logic by initializing the game state and starting the game thread
        gamePanel.startGameThread();// Initialize game state
        gamePanel.setupGame();// Start the thread that runs the game loop
    }
}
