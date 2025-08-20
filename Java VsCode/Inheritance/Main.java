package Inheritance;

public class Main {

    public static void main(String[] args) {
        Customer customer = new Customer();
        Employee employee = new Employee();

        System.out.println(customer);
        System.out.println(employee);
        
    }
    
    EmployeeManager employeeManager = new EmployeeManager();
    CustomerManager customerManager = new CustomerManager();
    
    
    
    
}
