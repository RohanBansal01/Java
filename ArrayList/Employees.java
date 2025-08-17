

/**
 * Create a Employee Object
 * empid,name,email,phoneno,dob,salary,designation;
 * Find the employee working in the sales department
 * Find the Employee whose name start with 'A'
 * Find the salary betweeen 2000-5000
 * Find the Employee with  Second MaxSalary
 * Find the Old Employee
 * Find the group of Managers
 * Employee with Unique Name
 *  * **/
import java.time.LocalDate;
import java.time.Period;
import java.util.*;

public class Employees {
    private int empid;
    private String name;
    private String email;
    private long phoneno;
    private String dob;
    private int salary;
    private String designation;

    // No-argument constructor
    public Employees() {
    }

    // Parameterized constructor
    public Employees(int empid, String name, String email, long phoneno, String dob, int salary, String designation) {
        this.empid = empid;
        this.name = name;
        this.email = email;
        this.phoneno = phoneno;
        this.dob = dob;
        this.salary = salary;
        this.designation = designation;
    }

    // Getters and Setters
    public int getEmpid() {
        return empid;
    }

    public void setEmpid(int empid) {
        this.empid = empid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public long getPhoneno() {
        return phoneno;
    }

    public void setPhoneno(long phoneno) {
        this.phoneno = phoneno;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    // Calculate age from date of birth
    public int getAge() {
        LocalDate birthDate = LocalDate.parse(dob);
        LocalDate currentDate = LocalDate.now();
        return Period.between(birthDate, currentDate).getYears();
    }

    @Override
    public String toString() {
        return "Employee [empid=" + empid + ", name=" + name + ", email=" + email + 
               ", phone=" + phoneno + ", dob=" + dob + ", salary=" + salary + 
               ", designation=" + designation + "]";
    }

    // 1. Find employees in Sales department
    public static List<Employees> findSalesEmployees(List<Employees> employees) {
        List<Employees> salesEmployees = new ArrayList<>();
        for (Employees emp : employees) {
            if (emp.getDesignation().equalsIgnoreCase("sales")) {
                salesEmployees.add(emp);
            }
        }
        return salesEmployees;
    }

    // 2. Find employees whose name starts with 'A'
    public static List<Employees> findEmployeesNameStartsWithA(List<Employees> employees) {
        List<Employees> result = new ArrayList<>();
        for (Employees emp : employees) {
            if (emp.getName().toUpperCase().startsWith("A")) {
                result.add(emp);
            }
        }
        return result;
    }

    // 3. Find employees with salary between 2000-5000
    public static List<Employees> findEmployeesWithSalaryRange(List<Employees> employees) {
        List<Employees> result = new ArrayList<>();
        for (Employees emp : employees) {
            if (emp.getSalary() >= 2000 && emp.getSalary() <= 5000) {
                result.add(emp);
            }
        }
        return result;
    }

    // 4. Find employee with second highest salary
    public static Employees findSecondHighestSalary(List<Employees> employees) {
        if (employees.size() < 2) return null;
        
        List<Employees> sortedList = new ArrayList<>(employees);
        Collections.sort(sortedList, new Comparator<Employees>() {
            @Override
            public int compare(Employees e1, Employees e2) {
                return e2.getSalary() - e1.getSalary();
            }
        });
        return sortedList.get(1);
    }

    // 5. Find oldest employee
    public static Employees findOldestEmployee(List<Employees> employees) {
        if (employees.isEmpty()) return null;
        
        Employees oldest = employees.get(0);
        for (Employees emp : employees) {
            if (emp.getAge() > oldest.getAge()) {
                oldest = emp;
            }
        }
        return oldest;
    }

    // 6. Find all managers
    public static List<Employees> findAllManagers(List<Employees> employees) {
        List<Employees> managers = new ArrayList<>();
        for (Employees emp : employees) {
            if (emp.getDesignation().equalsIgnoreCase("manager")) {
                managers.add(emp);
            }
        }
        return managers;
    }

    // 7. Find employees with unique names
    public static List<Employees> findEmployeesWithUniqueNames(List<Employees> employees) {
        List<Employees> result = new ArrayList<>();
        Map<String, Integer> nameCountMap = new HashMap<>();
        
        // Count occurrences of each name
        for (Employees emp : employees) {
            String name = emp.getName();
            nameCountMap.put(name, nameCountMap.getOrDefault(name, 0) + 1);
        }
        
        // Add employees with names that appear only once
        for (Employees emp : employees) {
            if (nameCountMap.get(emp.getName()) == 1) {
                result.add(emp);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        List<Employees> employees = new ArrayList<>();
        
        // Adding employees using a loop
        Object[][] employeeData = {
            {101, "Alice", "alice@company.com", 9876543210L, "1990-05-15", 4500, "Sales"},
            {102, "Bob", "bob@company.com", 8765432109L, "1985-11-20", 6000, "Manager"},
            {103, "Amy", "amy@company.com", 7654321098L, "1992-03-25", 3500, "Developer"},
            {104, "Alice", "alice2@company.com", 6543210987L, "1988-07-10", 5500, "Manager"},
            {105, "David", "david@company.com", 5432109876L, "1975-12-05", 7000, "Director"},
            {106, "Eva", "eva@company.com", 4321098765L, "1995-02-28", 3000, "Sales"}
        };
        
        for (Object[] data : employeeData) {
            employees.add(new Employees(
                (int)data[0], (String)data[1], (String)data[2],
                (long)data[3], (String)data[4], (int)data[5], (String)data[6]
            ));
        }

       
        System.out.println("All Employees:");
        for (Employees emp : employees) {
            System.out.println(emp);
        }

        System.out.println("\nSales Employees:");
        printEmployees(findSalesEmployees(employees));

        System.out.println("\nEmployees with names starting with 'A':");
        printEmployees(findEmployeesNameStartsWithA(employees));

        System.out.println("\nEmployees with salary between 2000-5000:");
        printEmployees(findEmployeesWithSalaryRange(employees));

        System.out.println("\nEmployee with second highest salary:");
        System.out.println(findSecondHighestSalary(employees));

        System.out.println("\nOldest employee:");
        System.out.println(findOldestEmployee(employees));

        System.out.println("\nAll Managers:");
        printEmployees(findAllManagers(employees));

        System.out.println("\nEmployees with unique names:");
        printEmployees(findEmployeesWithUniqueNames(employees));
    }


    private static void printEmployees(List<Employees> employees) {
        for (Employees emp : employees) {
            System.out.println(emp);
        }
    }
}
