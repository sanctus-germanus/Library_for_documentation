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
public class MaterialDao {
    private final JdbcTemplate jdbcTemplate;
@Autowired
    public MaterialDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
public List <Material> index () {return jdbcTemplate.query("SELECT * FROM material",
        new BeanPropertyRowMapper<>(Material.class));}
    public Material show (int id) {
        return jdbcTemplate.query("SELECT * FROM material WHERE id=?", new Object[]{id},
                        new BeanPropertyRowMapper<>(Material.class))
                .stream().findAny().orElse(null);
    }
    public void save (Material material) {
        jdbcTemplate.update("INSERT INTO material (title, types_id, category_id, device_id, year) VALUES (?,?,?,?,?)",
                material.getTitle(), material.getTypes_id(), material.getCategory_id(), material.getDevice_id(), material.getYear());
    }
    public void update (int id, Material updatedBook){
        jdbcTemplate.update("UPDATE material SET title=?, types_id=?, category_id=?, device_id=?, year =? WHERE id=?",
                updatedBook.getTitle(), updatedBook.getTypes_id(), updatedBook.getCategory_id(), updatedBook.getDevice_id(),
                updatedBook.getYear(), updatedBook.getId());
    }
    public void deleteMaterialById (int id) {
        jdbcTemplate.update("DELETE FROM material WHERE id=?", id);
    }
    public Optional <Employee> getMaterialOwner(int id) {
return jdbcTemplate.query("SELECT e.* FROM material m JOIN employee e on m.employee_id = e.id where m.id  = ?",
        new Object[] {id}, new BeanPropertyRowMapper<> (Employee.class)).stream().findAny();
    }
    public void release (int id) {
    jdbcTemplate.update("UPDATE material SET employee_id = NULL WHERE id = ?", id);
    }
    public void assign (int id, Employee selectedAbonent) {
    jdbcTemplate.update("UPDATE material SET employee_id = ? WHERE id = ?", selectedAbonent.getId(), id);
    }

}


