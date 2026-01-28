package ru.max.springsourse.dao;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import ru.max.springsourse.models.Type;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class TypeDao {

    private final JdbcTemplate jdbcTemplate;

    public TypeDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /* --- Список всех типов  --- */
    public List<Type> index() {
        return jdbcTemplate.query(
                "SELECT id, name FROM types ORDER BY name",
                new BeanPropertyRowMapper<>(Type.class)
        );
    }

    /* --- Отображение id → name  --- */
    public Map<Integer, String> getIdToName() {
        return index()
                .stream()
                .collect(Collectors.toMap(
                        Type::getId,
                        Type::getName
                ));
    }
}

