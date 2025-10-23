/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.design.user;

import java.util.ArrayList;

/**
 *
 * @author hesto
 */
public class User {
    
    private String user;
    private String pass;
    private int total;

    public ArrayList<String> cart = new ArrayList<>();

    /**
     * This creates the user account
     * 
     */
    public User() {
        
    }
    
    /**
     * Retrieves the username
     * @return String
     */
    public String getUser() {
        return this.user;
    }
    
    /** 
     * Retrieves the password
     * @return String
     */
    public String getPass() {
        return this.pass;
    }

    /**
     * Sets the username for the user.
     *
     * @param userName The username to be assigned.
     */
    public void setUsername(String userName) {
        this.user = userName;
    }

    /**
     * Sets the password for the user.
     *
     * @param pass The password to be assigned.
     */
    public void setPassword(String pass) {
        this.pass = pass;
    }

    /**
     * Sets the total value.
     *
     * @param total The total value to be set.
     */
    public void setTotal(int total) {
        this.total = total;
    }

    /**
     * Retrieves the total value.
     *
     * @return The current total value.
     */
    public int getTotal() {
        return this.total;
    }

    // User should have an active cart that is a datastructure until the application is closed
    // When it closes then we can load that to a hashmap file that contains all of the items and the user
}
