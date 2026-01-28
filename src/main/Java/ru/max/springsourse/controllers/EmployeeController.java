package ru.max.springsourse.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.max.springsourse.dao.EmployeeDao;
import ru.max.springsourse.models.Employee;
import ru.max.springsourse.util.EmployeeValidator;

import javax.validation.Valid;

@Controller
@RequestMapping("/people")
public class EmployeeController {
    private final EmployeeDao employeeDao;
    private final EmployeeValidator employeeValidator;

@Autowired
    public EmployeeController(EmployeeDao employeeDao, EmployeeValidator employeeValidator) {
        this.employeeDao = employeeDao;
    this.employeeValidator = employeeValidator;
}
    @GetMapping(produces = "text/plain; charset=utf-8")
    public String index (Model model) {
    model.addAttribute("abonents", employeeDao.index());
    return "views_common/employee";
    }
@GetMapping(value = "/{id}", produces = "text/plain; charset=utf-8")
public String show (@PathVariable("id") int id, Model model){
    model.addAttribute("person", employeeDao.show(id));
    model.addAttribute("books", employeeDao.getMaterialsByEmployeeId(id));
return "views_employee/show";
}
    @GetMapping("/new")
    public String addAbonent (Model model) {
        model.addAttribute("person", new Employee());
        return "views_employee/new";
    }
    @PostMapping()
    public String create (@ModelAttribute ("person") @Valid Employee person, BindingResult bindingResult) {
        if(bindingResult.hasErrors())
            return "views_employee/new";
        employeeDao.save(person);
        return "redirect:/people/";
    }
    @GetMapping("/{id}/edit")
    public String abonentEdit (Model model, @PathVariable ("id") int id) {
        model.addAttribute("person", employeeDao.show(id));
        return "views_add_or_edit_employee/edit_employee";
    }
    @PatchMapping("/{id}")
    public String abonentUpdate(@ModelAttribute("person") @Valid Employee abonent, BindingResult bindingResult, @PathVariable ("id") int id){
        if(bindingResult.hasErrors())
            return "views_add_or_edit_employee/edit_employee";
        employeeDao.update(id, abonent);
        return "redirect:/people/";
    }
@DeleteMapping("/{id}")
    public String deleteAbonent (@PathVariable("id") int id){
    employeeDao.deleteAbonentById(id);
    return "redirect:/people/";
}

}
