package com.dsacademy.service;

import com.dsacademy.exception.FileLoadException;
import com.dsacademy.model.Employee;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Класс для работы с файлами - чтение и запись.
 *
 * @see Employee
 *
 */
public class FileService {
    /**
     * Сохраняет список сотрудников в указанный файл.
     * Этот метод записывает данные сотрудников в файл в формате, определяемом методом Employee.toString().
     * Файл создаётся, если его не существует, или перезаписывается, если существует. Метод использует
     * try-with-resources для гарантированного закрытия записывающего потока после использования.
     *
     * @param employees - список сотрудников для сохранения
     * @param filename - имя или путь файла для записи
     * @throws IllegalArgumentException - если список сотрудников null или имя файла null/пустое
     * @throws RuntimeException - если возникает IOException при записи в файл, обёртывает оригинальное исключение
     */
    public void saveEmployeesToFile(List<Employee> employees, String filename) {
        if (employees == null) {
            throw new IllegalArgumentException("The list of employees cannot be null");
        }
        if (filename == null || filename.isEmpty()) {
            throw new IllegalArgumentException("The file name cannot be empty");
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Employee emp : employees) {
                writer.write(emp + "\n");
            }
        } catch (IOException e) {
            throw new RuntimeException("Error writing to file: " + filename, e);
        }
    }

    /**
     * Читает список сотрудников из указанного файла и возвращает его.
     * Метод парсит данные из файла
     * Пустые строки пропускаются. Если строка имеет некорректный формат (например, не число в поле id или salary),
     * она пропускается с выводом ошибки в консоль. Использует try-with-resources для гарантированного
     * закрытия потока чтения.
     *
     * @param filename имя или путь файла для чтения (не должно быть null или пустым)
     * @return список объектов Employee, загруженных из файла (пустой, если файл пустой или все строки некорректны)
     * @throws IllegalArgumentException если имя файла null или пустое
     * @throws FileLoadException если файл не найден (FileNotFoundException) или произошла ошибка чтения
     */
    public List<Employee> loadEmployeesFromFile(String filename) {
        if (filename == null || filename.isEmpty()) {
            throw new IllegalArgumentException("The file name cannot be empty");
        }

        List<Employee> employees = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int lineNumber = 0;  // Для информативных сообщений об ошибках
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) {
                    continue;  // Пропускаем пустые строки
                }
                try {
                    // Парсинг строки: разбиваем по "; "
                    String[] parts = line.split("; ");
                    if (parts.length != 4) {
                        throw new IllegalArgumentException("Uncorrect parts");
                    }

                    int id = -1;
                    String firstName = "";
                    String lastName = "";
                    int salary = -1;

                    for (String part : parts) {
                        String[] keyValue = part.split(": ", 2);  // 2 - чтобы value могло содержать ":"
                        if (keyValue.length != 2) {
                            throw new IllegalArgumentException("Uncorrect format key-value");
                        }
                        String key = keyValue[0].trim();
                        String value = keyValue[1].trim();

                        switch (key) {
                            case "id" -> id = Integer.parseInt(value);
                            case "first name" -> firstName = value;
                            case "last name" -> lastName = value;
                            case "salary" -> salary = Integer.parseInt(value);
                            default -> throw new IllegalArgumentException("Unknown part: " + key);
                        }
                    }

                    // Проверка, что все поля спаршены
                    if (id == -1 || firstName.isEmpty() || lastName.isEmpty() || salary == -1) {
                        throw new IllegalArgumentException("A required field is missing");
                    }

                    employees.add(new Employee(id, firstName, lastName, salary));
                } catch (Exception e) {
                    // Ошибка в строке: печатаем и продолжаем
                    System.out.println("String parsing error " + lineNumber + ": " + line +
                            " - " + e.getMessage() + ". Line missing.");
                }
            }
        } catch (IOException e) {
            // Файл не найден или другая IO-ошибка
            if (e instanceof FileNotFoundException) {
                throw new FileLoadException("File not found: " + filename, e);
            } else {
                throw new FileLoadException("Error reading file: " + filename, e);
            }
        }

        return employees;
    }
}
