package streams.q1;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

class Employee {
    private String name;
    private String department;
    private int salary;

    public Employee(String name, String department, int salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public int getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                '}';
    }
}

public class Demo {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee("Amit", "IT", 1200000),
                new Employee("Priya", "HR", 900000),
                new Employee("Rahul", "IT", 1500000),
                new Employee("Sneha", "Finance", 1100000),
                new Employee("Vikram", "IT", 1300000),
                new Employee("Neha", "HR", 1050000),
                new Employee("Arjun", "Finance", 1400000),
                new Employee("Kavya", "IT", 1500000),
                new Employee("Rohit", "Finance", 1000000),
                new Employee("Ananya", "HR", 1200000)
        );

        //salary greater than 10 lakh
        List<Employee> employeeListWithSalary10Lakh = employees.stream().filter(employee -> employee.getSalary() > 1000000).toList();
        //employees names from IT
        List<String> employeesFromIt = employees.stream().filter(e->("IT").equals(e.getDepartment())).map(employee -> employee.getName()).toList();

        //highest paid employee
        Employee highestPaidEmployee = employees.stream().sorted(Comparator.comparingInt((Employee e)->e.getSalary()).reversed()).findFirst().get();
        Employee highestPaidEmployeeV2 = employees.stream().max(Comparator.comparingInt(e->e.getSalary())).get();

        // group employees by department
        Map<String, List<Employee>> groupByDepartment = employees.stream().collect(Collectors.groupingBy(e->e.getDepartment()));

        // average salary per department
        Map<String, Double> avgSalaryPerDepartment = employees.stream().collect(Collectors.groupingBy(
                e->e.getDepartment() , Collectors.averagingInt(e->e.getSalary())
        ));

        // sorted and skip 1 and find first
        Integer secondHighestSalary = employees.stream().map(e->e.getSalary())
                .sorted(Comparator.comparingInt((Integer salary)->salary).reversed()).distinct().skip(1).findFirst().get();
        System.out.println(secondHighestSalary);

        // highest Paid Employee For Each Department
        Map<String, Employee> highestPaidEmployeeForEachDepartment = employees.stream().collect(Collectors.groupingBy(
                e->e.getDepartment() , Collectors.collectingAndThen(Collectors.toList(),
                        (List<Employee> employeeList) -> employeeList.stream().max(Comparator.comparingInt(e-> e.getSalary())).get())
        ));
        Map<String, Optional<Employee>> highestPaidEmployeeForEachDepartmentV2 = employees.stream().collect(Collectors.groupingBy(
                e-> e.getDepartment(), Collectors.maxBy(Comparator.comparingInt(e->e.getSalary()))
        ));

        System.out.println(highestPaidEmployeeForEachDepartmentV2);
    }
}
