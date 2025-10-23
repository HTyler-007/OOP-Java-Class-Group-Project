package com.design.recipefinder;

import com.design.gui.LoginPage;
import com.design.gui.RecipePage;
import com.design.user.User;
import javax.swing.*; 

/**
 *
 * @author hesto
 */
public class Recipefinder {

    /**
     * Main function for instantiating the program
     * @param args 
     */
    public static void main(String[] args) {
        launchLogin();
    }

    /**
     * Launches the login page for a new user session.
     * Once the login page is closed, it transitions to the recipe page.
     */
    public static void launchLogin() {
        User user = new User(); // Fresh user for each session
        LoginPage loginPage = new LoginPage(user);

        loginPage.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                // After login, show recipe page
                launchRecipePage(user);
            }
        });
    }
    
    /**
     * Launches the recipe page for the given user.
     * Once the recipe page is closed (e.g., on logout), it transitions back to the login page.
     *
     * @param user The user whose session will be used for the recipe page.
     */
    public static void launchRecipePage(User user) {
        RecipePage recipePage = new RecipePage(user);

        recipePage.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                // On logout, go back to login
                launchLogin();
            }
        });
    }
}

