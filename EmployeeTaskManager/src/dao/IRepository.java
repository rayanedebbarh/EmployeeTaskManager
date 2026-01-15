package dao;

import java.util.List;

/**
 * Generic Repository Interface defining CRUD operations
 * This interface separates the Business Layer from the Data Access Layer
 * @param <E> The entity type
 */
public interface IRepository<E> {

    /**
     * Saving an entity to the repository
     * @param entity to save
     * @return The saved entity
     */
    E save (E entity);

    /**
     * Updating an existing entity
     * @param entity The entity with updated information
     * @return The updated entity, or null if not found
     */
    E update(E entity);

    /**
     * Delete an entity by its ID
     * @param id The ID of the entity to delete
     * @return true if deleted, false if not found
     */
    boolean delete(int id);

    /**
     * Find an entity by its ID
     * @param id The ID to search for
     * @return The entity if found, null otherwise
     */
    E findById(int id);

    /**
     * Count all entities in the repository
     * @return The total count
     */
    long count();

    /**
     * Find all entities ordered by a specific field
     * @return List of all entities in order
     */
    List<E> findAllByOrderBy();

    /**
     * Find entities by a specific criteria
     * @param criteria The search criteria
     * @return List of matching entities
     */
    List<E> findBy(String criteria);
}
