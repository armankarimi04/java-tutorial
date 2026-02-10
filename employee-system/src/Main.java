import java.util.Scanner;

import employee.Developer;
import employee.Employee;
import employee.Manager;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Employee[] employees = new Employee[100];
        int count = 0;
        while (true) {
            System.out.println("--- Employee Management System ---");
            System.out.println("1. Add Manager");
            System.out.println("2. Add Developer");
            System.out.println("3. List Employees");
            System.out.println("4. Find Employee with the highest salary");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    // create manager
                    System.out.println("Enter name: ");
                    String mName = scanner.nextLine();
                    System.out.println("Enter department: ");
                    String mDepartment = scanner.nextLine();
                    System.out.println("Enter salary: ");
                    double mSalary = scanner.nextDouble();
                    System.out.println("Enter bonus: ");
                    double bonus = scanner.nextDouble();
                    employees[count++] = new Manager(mName, mDepartment, mSalary, bonus);
                    break;
                case 2:
                    // create developer
                    System.out.println("Enter name: ");
                    String dName = scanner.nextLine();
                    System.out.println("Enter department: ");
                    String dDepartment = scanner.nextLine();
                    System.out.println("Enter salary: ");
                    double dSalary = scanner.nextDouble();
                    System.out.println("Enter developer language: ");
                    String dLanguage = scanner.nextLine();
                    employees[count++] = new Developer(dName, dDepartment, dSalary, dLanguage);
                    break;
                case 3:
                    // list employees
                    // NOTE: we don't need to iterate the entire employees array
                    // so we use count
                    System.out.println("--- Employee List ---\n\n");
                    for (int i = 0; i < count; i++) {
                        employees[i].displayInfo();
                        System.out.println();
                    }
                    System.out.println("\n");
                    break;
                case 4:
                    // find employee with highest salary
                    if (count == 0) {
                        System.out.println("Employee list is empty.");
                        break;
                    }
                    Employee highest = employees[0];
                    for (int i = 0; i < count; i++) {
                        if (employees[i].getSalary() > highest.getSalary()) {
                            highest = employees[i];
                        }
                    }
                    System.out.println("--- Employee with highest salary: ");
                    highest.displayInfo();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    scanner.close();
                    return; // empty return
                    // exit
                default:
                    System.out.println("Invalid option. Try again...");
            }
        }
    }
}
