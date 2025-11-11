public class Employee {
    String name;
    double salary;

    public Employee(String name , double salary){
        this.name = name;
        this.salary = salary;
    }

    double annualSalary(){
        double doubleSalary = salary * 2;
        return doubleSalary;
    }

    void DisplaySalary(){
        System.out.println("annual salary is : " + annualSalary());
    }
}
