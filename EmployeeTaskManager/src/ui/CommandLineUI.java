package ui;

import model.Employee;
import model.Task;
import java.util.List;
import java.util.Scanner;

/**
 * Command Line User Interface
 * This is the presentation layer that interacts with users
 */
public class CommandLineUI {

    private App app;
    private Scanner scanner;

    public CommandLineUI() {
        this.app = new App();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Main menu loop
     */
    public void start() {
        System.out.println("==============================================");
        System.out.println("  Employee & Task Management System");
        System.out.println("==============================================\n");

        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    employeeMenu();
                    break;
                case 2:
                    taskMenu();
                    break;
                case 0:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.\n");
            }
        }
        scanner.close();
    }

    private void displayMainMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Employee Management");
        System.out.println("2. Task Management");
        System.out.println("0. Exit");
        System.out.println("-----------------");
    }

    // ========== EMPLOYEE MENU ==========

    private void employeeMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- EMPLOYEE MENU ---");
            System.out.println("1. Create Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Find Employee by ID");
            System.out.println("4. Search Employees");
            System.out.println("5. Update Employee");
            System.out.println("6. Delete Employee");
            System.out.println("7. Count Employees");
            System.out.println("0. Back to Main Menu");
            System.out.println("---------------------");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    createEmployee();
                    break;
                case 2:
                    viewAllEmployees();
                    break;
                case 3:
                    findEmployeeById();
                    break;
                case 4:
                    searchEmployees();
                    break;
                case 5:
                    updateEmployee();
                    break;
                case 6:
                    deleteEmployee();
                    break;
                case 7:
                    countEmployees();
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void createEmployee() {
        System.out.println("\n--- Create New Employee ---");
        String name = getStringInput("Enter name: ");
        String email = getStringInput("Enter email: ");
        String position = getStringInput("Enter position (e.g., Software Engineer): ");
        String department = getStringInput("Enter department (e.g., IT, HR, Sales): ");
        double salary = getDoubleInput("Enter salary: ");
        int yearsInCompany = getIntInput("Enter years in company: ");

        try {
            Employee employee = app.createEmployee(name, email, position, department, salary, yearsInCompany);
            System.out.println("✓ Employee created successfully! ID: " + employee.getId());
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }

    private void viewAllEmployees() {
        System.out.println("\n--- All Employees (Ordered by Name) ---");
        List<Employee> employees = app.getAllEmployeesOrderedByName();
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
        } else {
            for (Employee employee : employees) {
                System.out.println(employee);
            }
        }
    }

    private void findEmployeeById() {
        int id = getIntInput("Enter employee ID: ");
        Employee employee = app.findEmployeeById(id);
        if (employee != null) {
            System.out.println("Found: " + employee);
        } else {
            System.out.println("Employee not found.");
        }
    }

    private void searchEmployees() {
        String keyword = getStringInput("Enter search keyword: ");
        List<Employee> results = app.searchEmployees(keyword);
        System.out.println("\n--- Search Results ---");
        if (results.isEmpty()) {
            System.out.println("No employees found matching '" + keyword + "'");
        } else {
            for (Employee employee : results) {
                System.out.println(employee);
            }
        }
    }

    private void updateEmployee() {
        int id = getIntInput("Enter employee ID to update: ");
        Employee existing = app.findEmployeeById(id);
        if (existing == null) {
            System.out.println("Employee not found.");
            return;
        }

        System.out.println("Current: " + existing);
        String name = getStringInput("Enter new name: ");
        String email = getStringInput("Enter new email: ");
        String position = getStringInput("Enter new position: ");
        String department = getStringInput("Enter new department: ");
        double salary = getDoubleInput("Enter new salary: ");
        int yearsInCompany = getIntInput("Enter new years in company: ");

        try {
            app.updateEmployee(id, name, email, position, department, salary, yearsInCompany);
            System.out.println("✓ Employee updated successfully!");
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }

    private void deleteEmployee() {
        int id = getIntInput("Enter employee ID to delete: ");
        boolean deleted = app.deleteEmployee(id);
        if (deleted) {
            System.out.println("✓ Employee deleted successfully!");
        } else {
            System.out.println("Employee not found.");
        }
    }

    private void countEmployees() {
        long count = app.countEmployees();
        System.out.println("Total employees: " + count);
    }

    // ========== TASK MENU ==========

    private void taskMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- TASK MENU ---");
            System.out.println("1. Create Task");
            System.out.println("2. View All Tasks");
            System.out.println("3. Find Task by ID");
            System.out.println("4. Search Tasks");
            System.out.println("5. Update Task");
            System.out.println("6. Delete Task");
            System.out.println("7. Count Tasks");
            System.out.println("0. Back to Main Menu");
            System.out.println("-----------------");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    createTask();
                    break;
                case 2:
                    viewAllTasks();
                    break;
                case 3:
                    findTaskById();
                    break;
                case 4:
                    searchTasks();
                    break;
                case 5:
                    updateTask();
                    break;
                case 6:
                    deleteTask();
                    break;
                case 7:
                    countTasks();
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void createTask() {
        System.out.println("\n--- Create New Task ---");
        String taskName = getStringInput("Enter task name: ");
        String description = getStringInput("Enter description: ");
        int employeeId = getIntInput("Enter employee ID (who is assigned): ");
        String status = getStringInput("Enter status (e.g., Pending, In Progress, Completed): ");
        String dueDate = getStringInput("Enter due date (format: YYYY-MM-DD): ");

        try {
            Task task = app.createTask(taskName, description, employeeId, status, dueDate);
            System.out.println("✓ Task created successfully! ID: " + task.getId());
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }

    private void viewAllTasks() {
        System.out.println("\n--- All Tasks (Ordered by Due Date) ---");
        List<Task> tasks = app.getAllTasksOrderedByDueDate();
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
        } else {
            for (Task task : tasks) {
                System.out.println(task);
            }
        }
    }

    private void findTaskById() {
        int id = getIntInput("Enter task ID: ");
        Task task = app.findTaskById(id);
        if (task != null) {
            System.out.println("Found: " + task);
        } else {
            System.out.println("Task not found.");
        }
    }

    private void searchTasks() {
        String keyword = getStringInput("Enter search keyword: ");
        List<Task> results = app.searchTasks(keyword);
        System.out.println("\n--- Search Results ---");
        if (results.isEmpty()) {
            System.out.println("No tasks found matching '" + keyword + "'");
        } else {
            for (Task task : results) {
                System.out.println(task);
            }
        }
    }

    private void updateTask() {
        int id = getIntInput("Enter task ID to update: ");
        Task existing = app.findTaskById(id);
        if (existing == null) {
            System.out.println("Task not found.");
            return;
        }

        System.out.println("Current: " + existing);
        String taskName = getStringInput("Enter new task name: ");
        String description = getStringInput("Enter new description: ");
        int employeeId = getIntInput("Enter new employee ID: ");
        String status = getStringInput("Enter new status: ");
        String dueDate = getStringInput("Enter new due date (YYYY-MM-DD): ");

        try {
            app.updateTask(id, taskName, description, employeeId, status, dueDate);
            System.out.println("✓ Task updated successfully!");
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }

    private void deleteTask() {
        int id = getIntInput("Enter task ID to delete: ");
        boolean deleted = app.deleteTask(id);
        if (deleted) {
            System.out.println("✓ Task deleted successfully!");
        } else {
            System.out.println("Task not found.");
        }
    }

    private void countTasks() {
        long count = app.countTasks();
        System.out.println("Total tasks: " + count);
    }

    // ========== HELPER METHODS ==========

    private String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    private double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    // ========== MAIN METHOD ==========

    public static void main(String[] args) {
        CommandLineUI ui = new CommandLineUI();
        ui.start();
    }
}