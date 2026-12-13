package collections.q1.hashmap;

import java.util.HashSet;
import java.util.Set;

class Employee {
    private int id;
    private String name;

    // constructor

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public int hashCode(){
        return id;
    }

    @Override
    public boolean equals(Object other){
        if(other instanceof Employee employee){
            if(this.id != employee.id) return false;
            if(!this.name.equals(employee.name)) return false;
        }else{
            return false;
        }
        return true;
    }
}

// hashmap overdiding hashcode and equals
public class Demo {
    public static void main(String[] args) {
        Employee e1 = new Employee(1, "Rahul");
        Employee e2 = new Employee(1, "Rahul");

        Set<Employee> employees = new HashSet<>();

        employees.add(e1);
        employees.add(e2);

        System.out.println(employees.size());
    }
}
