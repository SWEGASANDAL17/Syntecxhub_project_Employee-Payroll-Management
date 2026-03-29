import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PayrollSystem service = new PayrollSystem();

        while (true) {
            System.out.println("\n--- Payroll System ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Update Salary");
            System.out.println("3. Process Payroll");
            System.out.println("4. Generate Payslip");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine(); // clear buffer
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Designation: ");
                    String designation = sc.nextLine();

                    System.out.print("Enter Basic Salary: ");
                    double salary = sc.nextDouble();

                    Employeee emp = new Employeee(name, designation, salary);
                    service.addEmployeee(emp);
                    break;

                case 2:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter New Salary: ");
                    double newSalary = sc.nextDouble();

                    service.updateSalary(id, newSalary);
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    int empId = sc.nextInt();

                    System.out.print("Enter HRA: ");
                    double hra = sc.nextDouble();

                    System.out.print("Enter DA: ");
                    double da = sc.nextDouble();

                    System.out.print("Enter Tax: ");
                    double tax = sc.nextDouble();

                    System.out.print("Enter Bonus: ");
                    double bonus = sc.nextDouble();

                    service.processPayroll(empId, hra, da, tax, bonus);
                    break;

                case 4:
                    System.out.print("Enter Employee ID: ");
                    int pid = sc.nextInt();

                    service.generatePayslip(pid);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}