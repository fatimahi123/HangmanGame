
class Person {
    protected String name;
    protected String address;

    Person() {
        name = "";
        address = "";
    }

    Person(String name, String address) {
        this.name = name;
        this.address = address;
    }
}

class Employee extends Person {
    protected int empNo;
    protected double pay;
    protected double houseRent;
    protected double medicalAllow;

    Employee() {
    }

    Employee(String name, String address, int empNo, double pay,
             double houseRent, double medicalAllow) {
        super(name, address);
        this.empNo = empNo;
        this.pay = pay;
        this.houseRent = houseRent;
        this.medicalAllow = medicalAllow;
    }

    double calcSalary() {
        return pay + (houseRent / 100 * pay) + (medicalAllow / 100 * pay);
    }
}

class Faculty extends Employee {
    protected String designation;
    protected String department;
    protected int yearsOfEducation;

    Faculty() {
    }

    Faculty(String name, String address, int empNo, double pay,
            double houseRent, double medicalAllow,
            String designation, String department, int yearsOfEducation) {

        super(name, address, empNo, pay, houseRent, medicalAllow);
        this.designation = designation;
        this.department = department;
        this.yearsOfEducation = yearsOfEducation;
    }

    @Override
    double calcSalary() {
        double salary = super.calcSalary();

        if (yearsOfEducation == 16)
            salary += 1500;
        else if (yearsOfEducation == 18)
            salary += 2000;
        else if (yearsOfEducation > 18)
            salary += 3000;

        return salary;
    }
}

public class lab9 {
    public static void main(String[] args) {

        Employee e = new Employee(
                "Ali", "Lahore", 101,
                50000, 20, 10);

        Faculty f = new Faculty(
                "Ahmed", "Lahore", 201,
                60000, 20, 10,
                "Professor", "Computer Engineering", 18);

        System.out.println("Employee Salary = " + e.calcSalary());
        System.out.println("Faculty Salary = " + f.calcSalary());
    }
}
