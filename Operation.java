package com.cluster;

import java.util.*;

class Employee {
    String name;
    int age;
    char designation;
    double salary;

    Employee(String name, int age, char designation, double salary) {
        this.name = name;
        this.age = age;
        this.designation = designation;
        this.salary = salary;
    }

    public void raiseSalary(int percent) {
        this.salary += this.salary * percent / 100.0;
    }
}

public class Operation {

    static Scanner sc = new Scanner(System.in);
    static List<Employee> employees = new ArrayList<>(); 

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nPlease enter your choice:");
            System.out.println("1. Create --- 2. Display --- 3. Raise Salary ---- 4. Exit");

            try {
                int choice = sc.nextInt();
                sc.nextLine();  

                switch (choice) {
                    case 1:
                        createEmployee();
                        break;

                    case 2:
                        displayEmployees();
                        break;

                    case 3:
                        raiseSalary();
                        break;

                    case 4:
                        System.out.println("Exiting... Thank you!");
                        return;

                    default:
                        System.out.println("Invalid option! Please enter a number between 1 and 4.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a valid number.");
                sc.nextLine(); 
            }
        }
    }

    static void createEmployee() {
        while (true) {
            try {
                System.out.print("Enter your name (no special characters, no consecutive spaces): ");
                String name = sc.nextLine();

                if (!isValidName(name)) {
                    System.out.println("Invalid name! Name should not contain special characters or consecutive spaces.");
                    continue;
                }

                System.out.print("Enter your age (20-60): ");
                int age = sc.nextInt();
                sc.nextLine();  

                if (age < 20 || age > 60) {
                    System.out.println("Invalid age! Please enter an age between 20 and 60.");
                    continue;
                }

                System.out.print("Enter your designation (P/M/T): ");
                char d = Character.toUpperCase(sc.next().charAt(0));
                sc.nextLine();  

                double salary = 0;
                if (d == 'P') salary = 20000;
                else if (d == 'M') salary = 25000;
                else if (d == 'T') salary = 15000;
                else {
                    System.out.println("Invalid designation! Please enter P, M, or T.");
                    continue;
                }

                Employee newEmployee = new Employee(name, age, d, salary);
                employees.add(newEmployee);
                System.out.println("Employee added successfully!");

                while (true) {
                    System.out.print("Do you want to add another? (Y/N): ");
                    String ch = sc.nextLine().trim();

                    if (ch.equalsIgnoreCase("Y")) {
                        break; // Continue adding another employee
                    } else if (ch.equalsIgnoreCase("N")) {
                        return; // Exit the employee creation process
                    } else {
                        System.out.println("Invalid option! Please enter Y or N.");
                    }
                }

            } catch (Exception e) {
                System.out.println("Error occurred while adding the employee. Please try again.");
                e.printStackTrace();
            }
        }
    }

    static boolean isValidName(String name) {
        return name.matches("^[A-Za-z]+( [A-Za-z]+)*$");
    }

    static void displayEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found!");
        } else {
            System.out.println("\n--- Employee Details ---");
            for (Employee emp : employees) {
                System.out.println("Name: " + emp.name
                        + ", Age: " + emp.age
                        + ", Designation: " + emp.designation
                        + ", Salary: " + emp.salary);
            }
        }
    }

    static void raiseSalary() {
        try {
            System.out.print("Enter name of employee: ");
            String name = sc.nextLine();

            Employee emp = findEmployeeByName(name);
            if (emp != null) {
                System.out.print("Enter raise percentage (1-10): ");
                int percent = sc.nextInt();
                sc.nextLine();  

                if (percent < 1 || percent > 10) {
                    System.out.println("Invalid percentage! Please enter a percentage between 1 and 10.");
                    return;
                }

                emp.raiseSalary(percent);
                System.out.println("Salary updated successfully!");
            } else {
                System.out.println("Employee not found!");
            }

        } catch (Exception e) {
            System.out.println("Error occurred while raising salary. Please try again.");
            e.printStackTrace();
        }
    }

    static Employee findEmployeeByName(String name) {
        for (Employee emp : employees) {
            if (emp.name.equalsIgnoreCase(name)) {
                return emp;
            }
        }
        return null;
    }
}
