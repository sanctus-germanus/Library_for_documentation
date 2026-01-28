package ru.max.springsourse.dao;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import ru.max.springsourse.models.Device;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class DeviceDao {

    private final JdbcTemplate jdbcTemplate;

    public DeviceDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /* --- Список всех устройств --- */
    public List<Device> index() {
        return jdbcTemplate.query(
                "SELECT id, name FROM devices ORDER BY name",
                new BeanPropertyRowMapper<>(Device.class)
        );
    }

    /* --- Карта id → name --- */
    public Map<Integer, String> getIdToName() {
        return index().stream()
                .collect(Collectors.toMap(
                        Device::getId,
                        Device::getName
                ));
    }
}

