package ru.max.springsourse.dao;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import ru.max.springsourse.models.Category;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class CategoryDao {

    private final JdbcTemplate jdbcTemplate;

    public CategoryDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /* --- Список всех носителей --- */
    public List<Category> index() {
        return jdbcTemplate.query(
                "SELECT id, name FROM category ORDER BY name",
                new BeanPropertyRowMapper<>(Category.class)
        );
    }

    /* --- Карта id → name для быстрого получения названия по id --- */
    public Map<Integer, String> getIdToName() {
        return index().stream()
                .collect(Collectors.toMap(
                        Category::getId,
                        Category::getName
                ));
    }
}