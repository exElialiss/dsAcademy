package com.dsacademy.service;

import com.dsacademy.exception.EmployeeNotFoundException;
import com.dsacademy.model.Employee;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Класс для работы с сотрудниками.
 * Поиск по уникальному идентификатору
 * Список сотрудников с определенной зарплатой
 * Создание Map из List
 */
public class EmployeeService {
    /**
     * Находит сотрудника в списке по его уникальному идентификатору.
     * @param id - целочисленный идентификатор сотрудника для поиска
     * @param employees - список сотрудников, в котором выполняется поиск
     * @throws EmployeeNotFoundException - если сотрудник с заданным ID не найден
     * @return возвращает сотрудника с нужным идентификатором
     */
    public Employee getEmployeeById(int id, List<Employee> employees) {
        for (Employee emp : employees) {
            if (emp.getId() == id) {
                return emp;
            }
        }
        throw new EmployeeNotFoundException("Employee with ID " + id + " not found");
    }

    /**
     * Находит сотрудников чья зарплата больше или равна targetSalary.
     * @param targetSalary - целочисленный параметр - зарплата
     * @param employees - список сотрудников, в котором выполянется поиск
     * @return возвращает новый список в котором только сотруднки с зарплатой больше или равной targetSalary
     */
    public List<Employee> getEmployeesBySalaryGreaterThan(int targetSalary, List<Employee> employees) {
        List<Employee> result = new ArrayList<>();
        for (Employee emp : employees) {
            if (emp.getSalary() >= targetSalary) {
                result.add(emp);
            }
        }
        return result;
    }

    /**
     * Преобразует список в HashMap, где ключом будет строка "id+" + id, а значением - сам сотрудник.
     * @param employees - список сотрудников
     * @return возвращает Map (HashMap) с сотрудниками
     */
    public Map<String, Employee> getEmployeeMap(List<Employee> employees) {
        Map<String, Employee> map = new HashMap<>();
        for (Employee emp : employees) {
            String key = "id" + emp.getId();
            map.put(key, emp);
        }
        return map;
    }
}
