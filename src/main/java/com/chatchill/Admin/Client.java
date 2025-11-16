package com.chatchill.Admin;

import java.util.Date;

public class Client {
    private Integer id;
    private String email;
    private String username;
    private String password;
    private Date date;
    private Date update_date;

    public Client(Integer id, String email, String username, String password, Date date, Date update_date) {
        this.id = id;
        this.email = email;
        this.username = username;
        this.password = password;
        this.date = date;
        this.update_date = update_date;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {  // Phương thức getter
        return username;
    }

    public void setUsername(String username) {  // Phương thức setter
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Date getUpdate_date() {
        return update_date;
    }

    public void setUpdate_date(Date update_date) {
        this.update_date = update_date;
    }
}
