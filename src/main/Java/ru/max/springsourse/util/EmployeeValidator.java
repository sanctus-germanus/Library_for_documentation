package ru.max.springsourse.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;
import ru.max.springsourse.dao.EmployeeDao;
import ru.max.springsourse.models.Employee;

@Component
public class EmployeeValidator implements Validator {

private final EmployeeDao employeeDao;
@Autowired
    public EmployeeValidator(EmployeeDao employeeDao) {
        this.employeeDao = employeeDao;
    }

    @Override
    public boolean supports(@NonNull Class<?> aClass) {
        return Employee.class.equals(aClass);
    }

    @Override
    public void validate(@NonNull Object o, @NonNull Errors errors) {
Employee abonent = (Employee) o;
if (employeeDao.getPersonByFullName(abonent.getFullName()).isPresent()) errors.rejectValue("fullName", "", "Человек с таким именем уже существует");}}
