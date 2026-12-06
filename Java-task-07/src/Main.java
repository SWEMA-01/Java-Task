

public class Main {
    public static void main(String[] args) {

        //1
        Account a1 = new Account("101", "Ahmed", 1000);
        Account a2 = new Account("102", "Ali");
        Account a3 = new Account("103", "Omar", 2000);

        a1.credit(500);
        a2.credit(300);
        a3.debit(500);

        a1.transferTo(a2, 300);

        System.out.println("===== Accounts =====");
        System.out.println(a1);
        System.out.println(a2);
        System.out.println(a3);

        System.out.println("----------------");

        //2
        Employee e1 = new Employee("E01", "Mohammed", 5000);
        Employee e2 = new Employee("E02", "Khalid", 6000);
        Employee e3 = new Employee("E03", "Sami", 7000);

        System.out.println("===== Employees =====");

        System.out.println(e1);
        System.out.println("Annual Salary: " + e1.getAnnualSalary());

        System.out.println(e2);
        System.out.println("Annual Salary: " + e2.getAnnualSalary());

        System.out.println(e3);
        System.out.println("Annual Salary: " + e3.getAnnualSalary());

        e1.raisedSalary(10);
        e2.raisedSalary(15);
        e3.raisedSalary(20);

        System.out.println("===== After Raise =====");
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);
    }
}
