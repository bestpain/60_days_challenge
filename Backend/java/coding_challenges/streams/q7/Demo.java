package streams.q7;

import streams.q4.Employee;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class Demo {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee(1, "Amit", "Engineering", "M", 28, 90000),
                new Employee(2, "Rahul", "Engineering", "M", 35, 150000),
                new Employee(3, "Vivek", "Engineering", "M", 32, 120000),
                new Employee(4, "Ravi", "Engineering", "M", 30, 110000),
                new Employee(5, "Arun", "Engineering", "M", 40, 150000),

                new Employee(6, "Priya", "HR", "F", 31, 80000),
                new Employee(7, "Neha", "HR", "F", 27, 95000),
                new Employee(8, "Kiran", "HR", "F", 29, 120000),

                new Employee(9, "Raj", "Finance", "M", 42, 110000),
                new Employee(10, "Arun", "Finance", "M", 39, 130000),
                new Employee(11, "Sonia", "Finance", "F", 35, 125000),
                new Employee(12, "Rohit", "Finance", "M", 39, 130000)
        );

        List<String> words = List.of(
                "java",
                "spring",
                "java",
                "docker",
                "spring",
                "java",
                "kafka",
                "docker",
                "spring",
                "java",
                "kafka"
        );

        //Q16 — Top 2 distinct salaries per department
        Map<String, List<Double>> distinctSalary = employees.stream().collect(Collectors.groupingBy(e -> e.department(),
                Collectors.collectingAndThen(Collectors.toList(), (List<Employee> empList) -> empList.stream()
                        .map(e -> e.salary()).distinct().sorted(Comparator.reverseOrder()).limit(2).toList())));

        Map<String, List<Double>> result =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                Employee::department,
                                Collectors.collectingAndThen(
                                        Collectors.mapping(
                                                Employee::salary,
                                                Collectors.toList()
                                        ),
                                        salaries -> salaries.stream()
                                                .distinct()
                                                .sorted(Comparator.reverseOrder())
                                                .limit(2)
                                                .toList()
                                )
                        ));

        //Q17 — Department with highest average salary
        Map.Entry<String, Double> avgSalaryPerDept =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                e -> e.department(),
                                Collectors.averagingDouble((Employee e) -> e.salary())
                        ))
                        .entrySet()
                        .stream()
                        .collect(Collectors.maxBy(
                                Comparator.comparingDouble(e -> e.getValue())
                        ))
                        .get();

        //Q18 — Most frequent word
        Map.Entry<String, Long> mostFrequentWord =
                words.stream().collect(Collectors.groupingBy((String word) -> word, Collectors.counting())).entrySet().stream()
                        .max(Comparator.comparingLong((Map.Entry<String, Long> e) -> e.getValue())).get();


        //Q19 — Second-highest salary employee per department
        Map<String, Employee> secondHighestSalaryPerDept = employees.stream()
                .collect(Collectors.groupingBy(e -> e.department(),
                Collectors.collectingAndThen(Collectors.toList(),
                        empList -> empList.stream().sorted(
                                Comparator.comparingDouble((Employee e) -> e.salary()).reversed())
                        .skip(1).findFirst().get()
        )));

        Map<String, Employee> secondHighestSalaryPerDeptV2 =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                e -> e.department(),
                                Collectors.collectingAndThen(
                                        Collectors.toList(),
                                        empList -> {
                                            Double secondSalary = empList.stream()
                                                    .map((Employee e) -> e.salary())
                                                    .distinct()
                                                    .sorted(Comparator.reverseOrder())
                                                    .skip(1)
                                                    .findFirst()
                                                    .get();

                                            return empList.stream()
                                                    .filter((Employee e) -> e.salary() == (secondSalary))
                                                    .findFirst()
                                                    .get();
                                        }
                                )
                        ));

        Supplier<List<Integer>> listSupplier = () -> new ArrayList<>();

        System.out.println(secondHighestSalaryPerDeptV2);



    }
}
