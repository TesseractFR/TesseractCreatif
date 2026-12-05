package onl.tesseract.creative.repository.generic;

/**
 * Abstract persistence layer to read and write entities from a data store
 */
public interface Repository<T, ID> {

    /**
     * Find an entity by its id
     * @return The entity mapped to this id, null if not found
     */
    T getById(ID id);

    /**
     * Persist the entity
     */
    T save(T entity);

}
