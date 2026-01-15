package dao;

import model.Employee;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import java.util.stream.Collectors;

/**
 * Employee Repository implementing the IRepository interface
 * Uses in-memory ArrayList or data storage
 */
public class EmployeeRepository implements IRepository<Employee> {

    // In-memory storage
    private List<Employee> employees = new ArrayList<>();
    private int nextId = 1;

    @Override
    public Employee save(Employee employee) {
        if (employee.getId() == 0) {
            employee.setId(nextId++);
        }
        employees.add(employee);
        return employee;
    }

    @Override
    public Employee update(Employee employee) {
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getId() == employee.getId()) {
                employees.set(i, employee);
                return employee;
            }
        }
        return null; // Not found
    }

    @Override
    public boolean delete(int id) {
        return employees.removeIf(employee -> employee.getId() == id);
    }

    @Override
    public Employee findById(int id) {
        return employees.stream()
                .filter(employee -> employee.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public long count() {
        return employees.size();
    }

    @Override
    public List<Employee> findAllByOrderBy() {
        // Order by name
        return employees.stream()
                .sorted(Comparator.comparing(Employee::getName))
                .collect(Collectors.toList());
    }

    @Override
    public List<Employee> findBy(String criteria) {
        // Search by name, email, position, or department containing the criteria
        return employees.stream()
                .filter(employee ->
                        employee.getName().toLowerCase().contains(criteria.toLowerCase()) ||
                                employee.getEmail().toLowerCase().contains(criteria.toLowerCase()) ||
                                employee.getPosition().toLowerCase().contains(criteria.toLowerCase()) ||
                                employee.getDepartment().toLowerCase().contains(criteria.toLowerCase()))
                .collect(Collectors.toList());
    }
}
