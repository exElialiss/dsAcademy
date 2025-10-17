package org.example;

import com.dsacademy.exception.EmployeeNotFoundException;
import com.dsacademy.exception.FileLoadException;
import com.dsacademy.model.Employee;
import com.dsacademy.service.EmployeeService;
import com.dsacademy.service.FileService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        String filename = "text.txt";  // Будет автоматически создан если его еще нет
        int id = 999;

        List<Employee> originalEmployees = Arrays.asList(
                new Employee(1, "John", "Smith", 40000),
                new Employee(2, "Rob", "Smirnov", 70000),
                new Employee(3, "Bob", "Bobov", 30000),
                new Employee(4, "Alex", "Alexov",70000),
                new Employee(5, "Tom", "Tomov",80000),
                new Employee(6, "Alex", "Alexov",12000),
                new Employee(7, "Alex", "Alexov",100000)
        );

        // Поиск сотрудника по id
        EmployeeService service = new EmployeeService();

        try {
            System.out.println(service.getEmployeeById(id, originalEmployees));
            System.out.println("--------------------------------");
        } catch (EmployeeNotFoundException e) {
            System.out.println("Employee with id = " + id + " not found");
            System.out.println("--------------------------------");
        }

        // Список сотрудников с зп >= 50000
        List<Employee> topSalaryEmployee = new ArrayList<>();
        topSalaryEmployee = service.getEmployeesBySalaryGreaterThan(50000, originalEmployees);

        // Сохранение в файл
        FileService fileService = new FileService();

        try {
            fileService.saveEmployeesToFile(topSalaryEmployee, filename);
            System.out.println("Succes: " + filename);
            System.out.println("--------------------------------");
        } catch (RuntimeException e) {
            System.out.println("Save error: " + e.getMessage());
            System.out.println("--------------------------------");

        }

        // Чтение из файла
        List<Employee> loadedEmployees = null;  // Новый пустой лист создастся внутри метода

        try {
            loadedEmployees = fileService.loadEmployeesFromFile(filename);  // Вызов метода — он вернёт список
            System.out.println("Successfully loaded employees: " + loadedEmployees.size());
            System.out.println("--------------------------------");

            // Вывод загруженных для проверки
            for (Employee emp : loadedEmployees) {
                System.out.println(emp);
            }
            System.out.println("--------------------------------");
        } catch (FileLoadException e) {
            System.out.println("Loading error: " + e.getMessage());
            System.out.println("--------------------------------");
            e.printStackTrace();  // Детали (cause покажет IOException)
        }

        // Map из List
        Map<String, Employee> employeeMap = service.getEmployeeMap(topSalaryEmployee);
        System.out.println(employeeMap);
        System.out.println("--------------------------------");
    }
}
