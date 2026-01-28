package ru.max.springsourse.models;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;
import java.util.Objects;

public class Category {
private Integer id;
    @NotEmpty(message = "Поле не может быть пустым")
    @Size(min = 2, max = 250, message = "Введите от 2 до 250 символов")
private String descr;
    @NotEmpty(message = "Поле не может быть пустым")
    @Size(min = 2, max = 50, message = "Введите от 2 до 50 символов")
private String name;

    public Category(String name) {
        this.name = name;
    }

    public Category() {
    }

    public Category(Integer id, String descr) {
        this.id = id;
        this.descr = descr;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return name;
    }
}
