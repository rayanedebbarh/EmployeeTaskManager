package business;

import dao.IRepository;
import model.Task;
import java.util.List;

/**
 * Task Service - Business Logic layer
 * Interacts with Data Access Layer through the IRepository interface
 */
public class TaskService {

    // Reference to the repository through the interface
    private IRepository<Task> taskRepository;

    // Constructor receives the repository implementation
    public TaskService(IRepository<Task> taskRepository) {
        this.taskRepository = taskRepository;
    }

    /**
     * Creating a new task
     */
    public Task createTask(String taskName, String description, int employeeId,
                           String status, String dueDate) {
        // Business logic: validate data
        if (taskName == null || taskName.trim().isEmpty()) {
            throw new IllegalArgumentException("Task name cannot be empty");
        }
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Status cannot be empty");
        }
        if (dueDate == null || dueDate.trim().isEmpty()) {
            throw new IllegalArgumentException("Due date cannot be empty");
        }

        Task task = new Task(0, taskName, description, employeeId, status, dueDate);
        return taskRepository.save(task);
    }

    /**
     * Updating an existing task
     */
    public Task updateTask(int id, String taskName, String description, int employeeId,
                           String status, String dueDate) {
        Task existing = taskRepository.findById(id);
        if (existing == null) {
            throw new IllegalArgumentException("Task with ID " + id + " not found");
        }

        existing.setTaskName(taskName);
        existing.setDescription(description);
        existing.setEmployeeId(employeeId);
        existing.setStatus(status);
        existing.setDueDate(dueDate);

        return taskRepository.update(existing);
    }

    /**
     * Deleting a task
     */
    public boolean deleteTask(int id) {
        return taskRepository.delete(id);
    }

    /**
     * Finding task by ID
     */
    public Task findTaskById(int id) {
        return taskRepository.findById(id);
    }

    /**
     * Getting total count of tasks
     */
    public long getTotalTasks() {
        return taskRepository.count();
    }

    /**
     * Getting all tasks ordered by due date
     */
    public List<Task> getAllTasksOrdered() {
        return taskRepository.findAllByOrderBy();
    }

    /**
     * Searching tasks by name, description, or status
     */
    public List<Task> searchTasks(String keyword) {
        return taskRepository.findBy(keyword);
    }
}
