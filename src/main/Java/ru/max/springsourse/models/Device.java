package ru.max.springsourse.models;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;

public class Device {
    private Integer id;
    @NotEmpty(message = "Поле не может быть пустым")
    @Size(min = 2, max = 50, message = "Введите от 2 до 50 символов")
    private String name;
    @NotEmpty(message = "Поле не может быть пустым")
    @Size(min = 2, max = 250, message = "Введите от 2 до 250 символов")
    private String descr;

    public Device (String name) {
        this.name = name;
    }

    public Device () {
    }

    public Device (Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}

