package ui;

import business.EmployeeService;
import business.TaskService;
import dao.EmployeeRepository;
import dao.TaskRepository;
import model.Employee;
import model.Task;
import java.util.List;

/**
 * ui.App - Facade class that provides a unified interface to all operations
 * This is the entry point for the UI layer
 */
public class App {

    private EmployeeService employeeService;
    private TaskService taskService;

    /**
     * Constructor initializes all layers
     */
    public App() {
        // Initialize Data Access Layer (repositories)
        EmployeeRepository employeeRepo = new EmployeeRepository();
        TaskRepository taskRepo = new TaskRepository();

        // Initialize Business Logic Layer (services) with repositories
        this.employeeService = new EmployeeService(employeeRepo);
        this.taskService = new TaskService(taskRepo);
    }

    // ========== EMPLOYEE OPERATIONS ==========

    public Employee createEmployee(String name, String email, String position,
                                   String department, double salary, int yearsInCompany) {
        return employeeService.createEmployee(name, email, position, department, salary, yearsInCompany);
    }

    public Employee updateEmployee(int id, String name, String email, String position,
                                   String department, double salary, int yearsInCompany) {
        return employeeService.updateEmployee(id, name, email, position, department, salary, yearsInCompany);
    }

    public boolean deleteEmployee(int id) {
        return employeeService.deleteEmployee(id);
    }

    public Employee findEmployeeById(int id) {
        return employeeService.findEmployeeById(id);
    }

    public long countEmployees() {
        return employeeService.getTotalEmployees();
    }

    public List<Employee> getAllEmployeesOrderedByName() {
        return employeeService.getAllEmployeesOrdered();
    }

    public List<Employee> searchEmployees(String keyword) {
        return employeeService.searchEmployees(keyword);
    }

    // ========== TASK OPERATIONS ==========

    public Task createTask(String taskName, String description, int employeeId,
                           String status, String dueDate) {
        return taskService.createTask(taskName, description, employeeId, status, dueDate);
    }

    public Task updateTask(int id, String taskName, String description, int employeeId,
                           String status, String dueDate) {
        return taskService.updateTask(id, taskName, description, employeeId, status, dueDate);
    }

    public boolean deleteTask(int id) {
        return taskService.deleteTask(id);
    }

    public Task findTaskById(int id) {
        return taskService.findTaskById(id);
    }

    public long countTasks() {
        return taskService.getTotalTasks();
    }

    public List<Task> getAllTasksOrderedByDueDate() {
        return taskService.getAllTasksOrdered();
    }

    public List<Task> searchTasks(String keyword) {
        return taskService.searchTasks(keyword);
    }
}