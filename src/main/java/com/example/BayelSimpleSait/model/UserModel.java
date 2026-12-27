package com.example.BayelSimpleSait.model;

import jakarta.persistence.*;

@Entity
@Table(name="username")
public class UserModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)


    private Long id;

    @Column(name = "username", length = 40)
    private String username;

    @Column(name="password")
    private String password;

    @Column(name="surname")
    private String surname;

    public UserModel(Long id, String username, String password,String surname) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.surname = surname;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public UserModel(){}
}
