package ru.max.springsourse.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import ru.max.springsourse.models.Employee;
import ru.max.springsourse.models.Material;

import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeDao {

    private final JdbcTemplate jdbcTemplate;
    @Autowired
    public EmployeeDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    public List<Employee> index (){
        return jdbcTemplate.query("SELECT id, full_name, role, date FROM employee", new BeanPropertyRowMapper<>(Employee.class));
    }
    public Employee show(int id) {
        return jdbcTemplate.query("SELECT * FROM employee WHERE id = ?", new Object[]{id},
                        new BeanPropertyRowMapper<>(Employee.class)
                )
                .stream().findAny().orElse(null);
    }
    public void save (Employee abonent) {
        jdbcTemplate.update("INSERT INTO employee(full_name, role, date) VALUES (?,?,?)", abonent.getFullName(),
                abonent.getRole(), abonent.getDate());
    }
    public void update (int id, Employee updatedAbonent){
jdbcTemplate.update("UPDATE employee SET full_name=?, role=?, date=? WHERE id=?", updatedAbonent.getFullName(),
        updatedAbonent.getRole(), updatedAbonent.getDate(),id);
    }
    public void deleteAbonentById (int id) {
        jdbcTemplate.update("DELETE FROM employee WHERE id=?", id);
    }
    public Optional <Employee> getPersonByFullName (String name) {
        return jdbcTemplate.query("SELECT * FROM employee WHERE full_name = ?", new Object[]{name},
                new BeanPropertyRowMapper <> (Employee.class)).stream().findAny();
    }
    public List <Material> getMaterialsByEmployeeId (int id) {
        return jdbcTemplate.query("SELECT * FROM material WHERE employee_id = ?",
                new Object[]{id}, new BeanPropertyRowMapper<>(Material.class));
    }
}
