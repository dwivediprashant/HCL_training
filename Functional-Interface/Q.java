import java.util.*;
import java.util.function.*;;;

class Employee {
    String name;
    int salary;

    Employee(String name, int salary) {

        this.name = name;
        this.salary = salary;
    }

    Employee(int salary) {
        this.name = "Prashant";
        this.salary = salary;
    }

}

public class Q {
    public static void main(String[] args) {
        ArrayList<Employee> allEmp = new ArrayList<>();
        // store all emp
        Consumer<Employee> storeEmp = emp -> {
            Employee e = new Employee(emp.name, emp.salary);
            allEmp.add(e);
        };

        // print all emp detail
        Consumer<List<Employee>> getAllEmpDetails = list -> {
            for (Employee e : list) {
                System.out.println(e.name + " & " + e.salary);
            }
        };
        // filter >40000 salary
        Function<List<Employee>, List<Employee>> filter = list -> {
            ArrayList<Employee> req = new ArrayList<>();
            for (Employee e : list) {
                if (e.salary > 40000) {
                    req.add(e);
                }
            }
            return req;
        };
        // employee name to uppercase
        Function<String, String> toUpper = name -> name.toUpperCase();
        // storing employees
        storeEmp.accept(new Employee("Vivek", 10000));
        storeEmp.accept(new Employee("Amit", 200000));
        storeEmp.accept(new Employee("Shashank", 500000));
        storeEmp.accept(new Employee(45000));// default name
        // display employees details
        System.out.println("==========All employee details==========");
        getAllEmpDetails.accept(allEmp);
        // get emp whose salary >40k
        System.out.println("=========Salary greater than 40K=============");
        List<Employee> reqEmp = filter.apply(allEmp);
        for (Employee e : reqEmp) {
            System.out.println(toUpper.apply(e.name) + " gets " + e.salary);
        }

    }
}
