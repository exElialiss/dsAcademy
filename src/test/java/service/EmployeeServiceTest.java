package service;

import com.dsacademy.exception.EmployeeNotFoundException;
import com.dsacademy.model.Employee;
import com.dsacademy.service.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeServiceTest {

    private EmployeeService service;
    private List<Employee> employees;

    @BeforeEach
    void setUp() {
        service = new EmployeeService();
        employees = Arrays.asList(
                new Employee(1, "John", "Smith", 40000),
                new Employee(2, "Rob", "Smirnov", 70000),
                new Employee(3, "Bob", "Bobov", 30000)
        );
    }

    @Test
    @DisplayName("getEmployeeById: Succes search ID")
    void testGetEmployeeById_Found() {
        Employee found = service.getEmployeeById(2, employees);
        assertEquals(2, found.getId());
        assertEquals("Rob", found.getFirstName());
    }

    @Test
    @DisplayName("getEmployeeById: Exception ID")
    void testGetEmployeeById_NotFound() {
        EmployeeNotFoundException exception = assertThrows(
                EmployeeNotFoundException.class,
                () -> service.getEmployeeById(999, employees)
        );
        assertEquals("Employee with ID 999 not found", exception.getMessage());
    }

    @Test
    @DisplayName("getEmployeesBySalaryGreaterThan: Succes")
    void testGetEmployeesBySalaryGreaterThan_Found() {
        List<Employee> result = service.getEmployeesBySalaryGreaterThan(50000, employees);
        assertEquals(1, result.size());
        assertFalse(result.stream().anyMatch(e -> e.getId() == 1));  // John < 50000
        assertTrue(result.stream().anyMatch(e -> e.getId() == 2));  // Rob > 50000
        assertFalse(result.stream().anyMatch(e -> e.getId() == 3)); // Bob < 50000
    }

    @Test
    @DisplayName("getEmployeesBySalaryGreaterThan: Not found")
    void testGetEmployeesBySalaryGreaterThan_NoMatches() {
        List<Employee> result = service.getEmployeesBySalaryGreaterThan(100000, employees);
        assertTrue(result.isEmpty());
        assertEquals(0, result.size());
    }

    @Test
    @DisplayName("getEmployeesBySalaryGreaterThan: empty list")
    void testGetEmployeesBySalaryGreaterThan_EmptyInput() {
        List<Employee> emptyList = new ArrayList<>();
        List<Employee> result = service.getEmployeesBySalaryGreaterThan(50000, emptyList);
        assertTrue(result.isEmpty());
        assertEquals(0, result.size());
    }
}