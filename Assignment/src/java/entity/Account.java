/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.util.ArrayList;

/**
 *
 * @author admin
 */
public class Account {

    private String username;
    private String password;
    private String displayname;
    private int id;
    private Role role;

    public Role getRole() {
        return role;
    }

    public Account() {
    }

    public Account(String username, String password, String displayname, int id, Role role) {
        this.username = username;
        this.password = password;
        this.displayname = displayname;
        this.id = id;
        this.role = role;
    }
    
    

    public void setRole(Role role) {
        this.role = role;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getDisplayname() {
        return displayname;
    }

    public void setDisplayname(String displayname) {
        this.displayname = displayname;
    }
}
