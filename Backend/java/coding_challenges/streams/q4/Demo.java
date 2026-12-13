package streams.q4;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

record EmployeeJoining(
        String name,
        LocalDate joiningDate
) {}

record EmployeeProjects(
        String name,
        List<String> projects
) {}

public class Demo {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee(1, "Amit", "Engineering", "M", 28, 90000),
                new Employee(2, "Rahul", "Engineering", "M", 35, 120000),
                new Employee(3, "Priya", "HR", "F", 31, 80000),
                new Employee(4, "Neha", "HR", "F", 27, 95000),
                new Employee(5, "Raj", "Finance", "M", 42, 110000),
                new Employee(6, "Karan", "Finance", "M", 38, 105000),
                new Employee(7, "Vivek", "Engineering", "M", 32, 120000)
        );

        List<EmployeeJoining> employeesList = List.of(
                new EmployeeJoining("Amit",  LocalDate.of(2020, 5, 10)),
                new EmployeeJoining("Rahul", LocalDate.of(2021, 8, 12)),
                new EmployeeJoining("Priya", LocalDate.of(2022, 11, 20)),
                new EmployeeJoining("Neha",  LocalDate.of(2023, 2, 15)),
                new EmployeeJoining("Raj",   LocalDate.of(2023, 6, 18))
        );

        List<EmployeeProjects> employeesProjects = List.of(
                new EmployeeProjects("Amit", List.of("P1", "P2")),
                new EmployeeProjects("Rahul", List.of("P2", "P3")),
                new EmployeeProjects("Priya", List.of("P1", "P3", "P4")),
                new EmployeeProjects("Neha", List.of("P4", "P5")),
                new EmployeeProjects("Raj", List.of("P2", "P5"))
        );

        //Q1 — Highest-paid employee by department
        Map<String, Optional<Employee>> highestPaidEmployeeByDepartment = employees.stream().collect(
                Collectors.groupingBy(e -> e.department(), Collectors.maxBy(Comparator.comparingDouble(e -> e.salary())))
        );

        //Second-highest distinct salary
        Map<String, Optional<Employee>> SecondHighestDistinctSalary = employees.stream().collect(
                Collectors.groupingBy(e -> e.department(), Collectors.collectingAndThen(
                        Collectors.toList(),
                        empList -> empList.stream().sorted(Comparator.comparingDouble((Employee e) -> e.salary()).reversed())
                                .skip(1).findFirst()
                ))
        );

        //Find employees matching a condition
        employees.stream().filter(e -> e.salary() > 150000).toList();
        employees.stream().filter(e -> e.salary() >= 50000).toList();
        employees.stream().filter(e -> !e.department().equals("Intern")).toList();

        //find the first employee who joined after 2022.
        EmployeeJoining joiningAfter2022= employeesList.stream().
                filter(e-> e.joiningDate().isAfter(LocalDate.of(2022, 1, 1))).findFirst().orElseGet(null);

        //Q5 — Unique projects
        List<String> projects = employeesProjects.stream().flatMap(e-> e.projects().stream()).distinct().toList();


        System.out.println(projects);

    }
}
