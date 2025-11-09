package models;

import java.util.List;

public class Employee {
    public String name;
    public int age;
    public List<String> skills;
    public Department department;

    public static class Department {
        public String name;
        public int floor;
    }
}

