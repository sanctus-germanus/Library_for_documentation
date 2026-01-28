package ru.max.springsourse.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.max.springsourse.dao.*;
import ru.max.springsourse.models.Employee;
import ru.max.springsourse.models.Material;

import javax.validation.Valid;
import java.util.Map;
import java.util.Optional;

@Controller
@RequestMapping("/materials")
public class MaterialController {
    private final MaterialDao materialDao;
    private final EmployeeDao employeeDao;
    private final TypeDao typeDao;
    private final CategoryDao categoryDao;
    private final DeviceDao deviceDao;
    @Autowired
    public MaterialController(MaterialDao materialDao, EmployeeDao employeeDao, TypeDao typeDao,
                              CategoryDao categoryDao, DeviceDao deviceDao) {
        this.materialDao = materialDao;
        this.employeeDao = employeeDao;
        this.typeDao = typeDao;
        this.categoryDao = categoryDao;
        this.deviceDao = deviceDao;
    }
    @GetMapping
    public String index (Model model) {
        model.addAttribute("materials", materialDao.index());
        return "views_common/materials";
    }
    @GetMapping(value = "/{id}")
    public String show (@PathVariable("id") int id, Model model, @ModelAttribute ("person") Employee abonent){
        model.addAttribute("works", materialDao.show(id));
        Map<Integer, String> typesMap      = typeDao.getIdToName();
        Map<Integer, String> categoryMap   = categoryDao.getIdToName();
        Map<Integer, String> deviceMap     = deviceDao.getIdToName();

        model.addAttribute("works", materialDao.show(id));
        model.addAttribute("typesMap",    typesMap);
        model.addAttribute("categoryMap", categoryMap);
        model.addAttribute("deviceMap",   deviceMap);
        Optional <Employee> materialOwner = materialDao.getMaterialOwner(id);
        if (materialOwner.isPresent()) model.addAttribute("owner", materialOwner.get());
        else model.addAttribute("people", employeeDao.index());
        return "views_materials/show_material";
    }
    @GetMapping("/new")
    public String addMaterial (Model model) {
        model.addAttribute("material", new Material());
        model.addAttribute("types", typeDao.index());
        model.addAttribute("categories", categoryDao.index());
        model.addAttribute("devices", deviceDao.index());
        return "views_materials/new_material";
    }
    @PostMapping()
    public String create (@ModelAttribute("works") @Valid Material material, BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            return "views_materials/new_material";
        materialDao.save(material);
        return "redirect:/materials/";}

    @GetMapping("/{id}/edit")
    public String materialEdit (Model model, @PathVariable("id") int id) {
        model.addAttribute("works", materialDao.show(id));
        model.addAttribute("types", typeDao.index());
        model.addAttribute("categories", categoryDao.index());
        model.addAttribute("devices", deviceDao.index());
        return "views_add_or_edit_materials/edit_material";
    }
    @PatchMapping("/{id}")
    public String materialUpdate(@ModelAttribute("works") @Valid Material material, BindingResult bindingResult,
                                 @PathVariable ("id") int id){
        if (bindingResult.hasErrors())
            return "views_add_or_edit_materials/edit_material";
        materialDao.update(id, material);
        return "redirect:/materials/";
    }
    @DeleteMapping("/{id}")
    public String deleteMaterial (@PathVariable("id") int id){
        materialDao.deleteMaterialById(id);
        return "redirect:/materials/";
    }
    @PatchMapping ("/{id}/release")
    public String release (@PathVariable("id") int id) {
        materialDao.release(id);
        return "redirect:/materials/" + id;
    }
    @PatchMapping ("/{id}/assign")
    public String assign (@PathVariable("id") int id, @ModelAttribute("person") Employee selectedAbonent) {
        materialDao.assign(id, selectedAbonent);
        return "redirect:/materials/" + id;
    }

}
