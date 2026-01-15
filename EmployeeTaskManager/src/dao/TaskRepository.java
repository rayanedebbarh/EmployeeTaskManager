package dao;

import model.Task;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Task Repository implementing the IRepository interface
 * Uses in-memory ArrayList for data storage
 */
public class TaskRepository implements IRepository<Task> {

    // In-memory storage
    private List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    @Override
    public Task save(Task task) {
        if (task.getId() == 0) {
            task.setId(nextId++);
        }
        tasks.add(task);
        return task;
    }

    @Override
    public Task update(Task task) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId() == task.getId()) {
                tasks.set(i, task);
                return task;
            }
        }
        return null; // Not found
    }

    @Override
    public boolean delete(int id) {
        return tasks.removeIf(task -> task.getId() == id);
    }

    @Override
    public Task findById(int id) {
        return tasks.stream()
                .filter(task -> task.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public long count() {
        return tasks.size();
    }

    @Override
    public List<Task> findAllByOrderBy() {
        // Order by due date
        return tasks.stream()
                .sorted(Comparator.comparing(Task::getDueDate))
                .collect(Collectors.toList());
    }

    @Override
    public List<Task> findBy(String criteria) {
        // Search by task name, description, or status containing the criteria
        return tasks.stream()
                .filter(task ->
                        task.getTaskName().toLowerCase().contains(criteria.toLowerCase()) ||
                                task.getDescription().toLowerCase().contains(criteria.toLowerCase()) ||
                                task.getStatus().toLowerCase().contains(criteria.toLowerCase()))
                .collect(Collectors.toList());
    }
}