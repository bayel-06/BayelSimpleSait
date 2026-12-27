package com.example.BayelSimpleSait.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserDto {
    @NotBlank(message ="заполните поле")
    @Pattern(regexp = "^\\S+$", message = "Имя не должно содержать пробелов")
    private String username;

    @NotBlank(message ="заполните поле")
    @Pattern(regexp = "^\\S+$", message = "Имя не должно содержать пробелов")
    private String surname;


    @NotBlank(message = "заполните поле")
    private String password;


    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }
}
