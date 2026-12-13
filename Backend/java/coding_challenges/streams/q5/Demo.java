package streams.q5;

import streams.q4.Employee;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Demo {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee(1, "Amit", "Engineering", "M", 28, 90000),
                new Employee(2, "Rahul", "Engineering", "M", 35, 120000),
                new Employee(3, "Vivek", "Engineering", "F", 32, 110000),

                new Employee(4, "Priya", "HR", "F", 31, 80000),
                new Employee(5, "Neha", "HR", "F", 27, 95000),

                new Employee(6, "Raj", "Finance", "M", 42, 110000)
        );

        // Q6 — Count employees by department
        Map<String, Long> countEmployeesByDepartment = employees.stream().collect(Collectors.groupingBy(e -> e.department(), Collectors.counting()));

        //Q7 — Average salary by department
        Map<String, Double> avgSalaryByDepartment = employees.stream().collect(Collectors.groupingBy(e -> e.department(),
                Collectors.averagingDouble(e -> e.salary())));

        //Q8 — Highest-paid employee name by department
        Map<String, String> highestPaidEmployeesNameByDepartment = employees.stream().collect(Collectors.groupingBy(e -> e.department(),
                Collectors.collectingAndThen(Collectors.toList(), empList -> empList.stream().
                        max(Comparator.comparingDouble((Employee e) -> e.salary()))
                        .map(e -> e.name()).get())));

        //Q9 — Department → Gender → Count
        Map<String, Map<String, Long>> countByGenderAndDepartment =  employees.stream().collect(Collectors.groupingBy(e -> e.department(),
                Collectors.collectingAndThen(Collectors.toList(), empList ->
                        empList.stream().collect(Collectors.groupingBy((Employee e )->e.gender(), Collectors.counting())))));

        Map<String, Map<String, Long>> countByGenderAndDepartmentV2 =  employees.stream().collect(Collectors.groupingBy(e -> e.department(),
                        Collectors.groupingBy((Employee e )->e.gender(), Collectors.counting())));

        //Q10 — Grouping + downstream transformation
        Map<String, List<String>> employeesNamesPerDepartment = employees.stream().collect(Collectors.groupingBy(e -> e.department(),
                Collectors.collectingAndThen(Collectors.toList() , empList ->
                        empList.stream().map(e -> e.name()).toList())));

        Map<String, List<String>> employeesNamesPerDepartmentV2 = employees.stream().collect(Collectors.groupingBy(e -> e.department(),
                Collectors.mapping((Employee emp) -> emp.name() , Collectors.toList())));

        System.out.println(employeesNamesPerDepartmentV2);
    }
}
