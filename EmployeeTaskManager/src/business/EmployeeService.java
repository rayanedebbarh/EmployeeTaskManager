package business;

import dao.IRepository;
import model.Employee;
import java.util.List;

/**
 * Employee Service
 * Interacts with Data Access Layer through the IRepository interface
 */
public class EmployeeService {

    // Reference to the repository through the interface
    private IRepository<Employee> employeeRepository;

    // Constructor receives the repository implementation
    public EmployeeService(IRepository<Employee> employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    /**
     * Creating a new employee
     */
    public Employee createEmployee(String name, String email, String position,
                                   String department, double salary, int yearsInCompany) {

        // Business logic
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name cannot be empty");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email format");
        }
        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative");
        }
        if (yearsInCompany < 0) {
            throw new IllegalArgumentException("Years in company cannot be negative");
        }

        Employee employee = new Employee(0, name, email, position, department, salary, yearsInCompany);
        return employeeRepository.save(employee);
    }

    /**
     * Updating an existing employee
     */
    public Employee updateEmployee(int id, String name, String email, String position,
                                   String department, double salary, int yearsInCompany) {
        Employee existing = employeeRepository.findById(id);
        if (existing == null) {
            throw new IllegalArgumentException("Employee with ID " + id + " not found");
        }

        existing.setName(name);
        existing.setEmail(email);
        existing.setPosition(position);
        existing.setDepartment(department);
        existing.setSalary(salary);
        existing.setYearsInCompany(yearsInCompany);

        return employeeRepository.update(existing);
    }

    /**
     * Deleting an employee
     */
    public boolean deleteEmployee(int id) {
        return employeeRepository.delete(id);
    }

    /**
     * Finding an employee by ID
     */
    public Employee findEmployeeById(int id) {
        return employeeRepository.findById(id);
    }

    /**
     * Getting total count of employees
     */
    public long getTotalEmployees() {
        return employeeRepository.count();
    }

    /**
     * Getting all employees ordered by name
     */
    public List<Employee> getAllEmployeesOrdered() {
        return employeeRepository.findAllByOrderBy();
    }

    /**
     * Searching employees by name, email, position, or department
     */
    public List<Employee> searchEmployees(String keyword) {
        return employeeRepository.findBy(keyword);
    }
}
