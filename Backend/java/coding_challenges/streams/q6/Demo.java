package streams.q6;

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
                new Employee(3, "Priya", "HR", "F", 31, 80000),
                new Employee(4, "Neha", "HR", "F", 27, 150000),
                new Employee(5, "Raj", "Finance", "M", 42, 110000)
        );

        List<Integer> numbers = List.of(
                10, 20, 30, 40, 50
        );

        //Q11 — Maximum salary employee
        System.out.println(employees.stream().max(Comparator.comparingDouble(e -> e.salary())));

        //Calculate the total salary
        System.out.println(employees.stream().collect(Collectors.summingDouble(e -> e.salary())));
        System.out.println(employees.stream().mapToDouble(e -> e.salary()).sum());

        //Q13 — Product using reduction
        System.out.println(numbers.stream().reduce(1,(a, b) -> a * b));

        //Q14 — Total salary by department
        Map<String, Double> salaryByDept = employees.stream().collect(Collectors.groupingBy(e -> e.department(),
                Collectors.summingDouble(e -> e.salary())));

        System.out.println(salaryByDept);

        Map<Boolean , List<Employee>>  age30 = employees.stream().collect(
                Collectors.partitioningBy(e-> e.age() >= 30));
        System.out.println(age30);
    }
}
