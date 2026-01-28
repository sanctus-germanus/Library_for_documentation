package ru.max.springsourse.models;

import javax.validation.constraints.*;

public class Employee {
    private Integer id;
    @NotEmpty(message = "Поле не может быть пустым")
    @Size(min = 2, max = 50, message = "Введите от 2 до 50 символов")
    private String fullName;
    @NotEmpty(message = "Поле не может быть пустым")
    @Size(min = 2, max = 50, message = "Введите от 2 до 50 символов")
    private String role;
    @Min(value = 1920, message = "Дата рождения не может быть ранее 1920 года")
    @Max(value = 2020, message = "Дата рождения не может быть позже 2020 года")
    @NotNull(message = "Поле не может быть пустым")
    private Integer date;

    public Employee() {
    }

    public Employee(String name, Integer date, Integer id) {
        this.fullName = name;
        this.date = date;
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String name) {
        this.fullName = name;
    }

    public Integer getDate() {
        return date;
    }
    public void setDate(Integer date) {this.date = date;}

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}

