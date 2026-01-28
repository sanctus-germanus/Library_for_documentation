package ru.max.springsourse.models;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;

public class Material {
    private Integer id;
    @NotEmpty(message = "Наименование материала не может быть пустым")
    private String title;
    private int year;
    private Integer device_id;
    private Integer employee_id;
    private Integer types_id;
    private Integer category_id;

    public Material() {
    }

    public Material(String title, Integer id) {
        this.title = title;
        this.id = id;
    }

    public Material(Integer id, String title, Integer year, Integer device_id, Integer employee_id, Integer types_id,
                    Integer category_id) {
        this.id = id;
        this.title = title;
        this.year = year;
        this.device_id = device_id;
        this.employee_id = employee_id;
        this.types_id = types_id;
        this.category_id = category_id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Integer getDevice_id() {
        return device_id;
    }

    public void setDevice_id(Integer device_id) {
        this.device_id = device_id;
    }

    public Integer getEmployee_id() {
        return employee_id;
    }

    public void setEmployee_id(Integer employee_id) {
        this.employee_id = employee_id;
    }

    public Integer getTypes_id() {
        return types_id;
    }

    public void setTypes_id(Integer types_id) {
        this.types_id = types_id;
    }

    public Integer getCategory_id() {
        return category_id;
    }

    public void setCategory_id(Integer category_id) {
        this.category_id = category_id;
    }

}

