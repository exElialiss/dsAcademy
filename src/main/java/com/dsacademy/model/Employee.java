package com.dsacademy.model;

import java.util.Objects;

public class Employee {
    private int id; // Уникальный номер сотрудника
    private String firstName; // Имя сотрудника
    private String lastName; // Фамилия сотрудника
    private int salary; // зарплата сотрудника

    public Employee(int id, String firstName, String lastName, int salary) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
    }

    public Employee() {
        this.id = 0;
        this.firstName = "Unknown";
        this.lastName = "Unknown";
        this.salary = 0;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "id: " + getId() + "; first name: " + getFirstName() + "; last name: " + getLastName() + "; salary: " + getSalary();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true; // Сам себя
        }
        if (obj == null || !(obj instanceof Employee)) {
            return false; // Не тот тип или null
        }
        Employee other = (Employee) obj; // Приведение
        return this.id == other.id; // Сравнение только по id
    }

    @Override
    public int hashCode() {
        return Objects.hash(id); // Хеш только от id (согласован с equals)
    }
}
