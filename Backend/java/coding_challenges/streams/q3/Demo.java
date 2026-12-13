package streams.q3;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

record Employee(
        int id,
        String name,
        String department,
        int salary
) {
}


public class Demo {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee(1, "A", "IT", 90000),
                new Employee(2, "B", "IT", 120000),
                new Employee(3, "C", "HR", 110000),
                new Employee(4, "D", "HR", 110000),
                new Employee(5, "E", "Sales", 95000),
                new Employee(6, "F", "Sales", 130000),
                new Employee(7, "G", "IT", 120000),
                new Employee(7, "Wrong", "IT", 120000),
                new Employee(7, "G", "Sales", 120000)

        );

        // remove duplicate employees of each department, an employee can work in multiple departments but not twice entry in same dept.
        Map<String, Map<Integer, String>> result = employees.stream().collect(Collectors.groupingBy(e -> e.department(),
                Collectors.toMap((Employee emp) -> emp.id(), e -> e.name(), (oldValue, newValue) -> oldValue)));


        // Find the highest-paid employee(s) in each department using tomap
        Comparator<Employee> comparator = Comparator.comparingInt(e -> e.salary());

        Map<String, Employee> result1 = employees.stream().collect(Collectors.toMap(
                e->e.department() , e -> e , (Employee e1, Employee e2) -> comparator.compare(e1,e2)>= 0 ? e1 : e2
        ));

        // Find the highest-paid employee(s) in each department using grouping
        Map<String, Optional<Employee>> result2 = employees.stream().collect(Collectors.groupingBy(e->e.department(),
                Collectors.maxBy(Comparator.comparingInt(e ->e.salary()))));


        Map<String, List<Employee>> result4 = employees.stream().collect(Collectors.groupingBy(e->e.department() , Collectors.collectingAndThen(
                Collectors.toList(),
                employeesList -> employeesList.stream().sorted(Comparator.comparingInt((Employee e)->e.salary()).reversed()).limit(2).toList()
        )));


        System.out.println(result4);


    }
}
