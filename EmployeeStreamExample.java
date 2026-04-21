package StreamAPI.Assignment2;

import java.util.*;
import java.util.stream.Collectors;

class Employee {
    int id;
    String name;
    double salary;
    String department;

    Employee(int id, String name, double salary, String department) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = department;
    }

    public double getSalary() { return salary; }
    public String getDepartment() { return department; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return name + " (" + salary + ")";
    }
}

public class EmployeeStreamExample {
    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee(1, "Alice", 60000, "IT"),
                new Employee(2, "Bob", 40000, "HR"),
                new Employee(3, "Charlie", 70000, "IT"),
                new Employee(4, "David", 50000, "Finance"),
                new Employee(5, "Eve", 55000, "HR")
        );

        // a) Highest salary
        Employee highest =
                employees.stream()
                        .max(Comparator.comparing(Employee::getSalary))
                        .orElse(null);
        System.out.println("Highest salary: " + highest);

        // b) Group by department
        Map<String, List<Employee>> byDept =
                employees.stream()
                        .collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println("Grouped by department: " + byDept);

        // c) Average salary per department
        Map<String, Double> avgSalary =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.averagingDouble(Employee::getSalary)
                        ));
        System.out.println("Average salary: " + avgSalary);

        // d) Salary > 50000
        List<Employee> highEarners =
                employees.stream()
                        .filter(e -> e.getSalary() > 50000)
                        .collect(Collectors.toList());
        System.out.println("Salary > 50000: " + highEarners);

        // e) Sort by salary (descending)
        List<Employee> sorted =
                employees.stream()
                        .sorted(Comparator.comparing(Employee::getSalary).reversed())
                        .collect(Collectors.toList());
        System.out.println("Sorted (desc): " + sorted);

        // f) Second highest salary
        Double secondHighest =
                employees.stream()
                        .map(Employee::getSalary)
                        .distinct()
                        .sorted(Comparator.reverseOrder())
                        .skip(1)
                        .findFirst()
                        .orElse(null);
        System.out.println("Second highest salary: " + secondHighest);
    }
}