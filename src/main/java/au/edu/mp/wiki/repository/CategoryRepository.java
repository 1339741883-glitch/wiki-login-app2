package au.edu.mp.wiki.repository;

import au.edu.mp.wiki.model.Category;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * In-memory store for the wiki categories.
 * A Map keyed by category id keeps lookup simple and keeps insertion order
 * so the categories page renders in a tidy order.
 */
@Repository
public class CategoryRepository {

    private final Map<Integer, Category> categories = new LinkedHashMap<>();
    private int nextId = 1;

    public CategoryRepository() {
        // Sample starter categories shown on the public categories page.
        save(new Category(0, "History", "People, events and ideas from the past."));
        save(new Category(0, "Nature", "Animals, plants and the natural world."));
        save(new Category(0, "Technology", "Programming and information technology."));
    }

    /** All categories, newest order kept as inserted. */
    public List<Category> findAll() {
        return new ArrayList<>(categories.values());
    }

    /** Finds one category by id. */
    public Optional<Category> findById(int id) {
        return Optional.ofNullable(categories.get(id));
    }

    /** Creates a new category or updates an existing one. */
    public Category save(Category category) {
        int id = category.id() == 0 ? nextId++ : category.id();
        Category saved = new Category(id, category.name(), category.description());
        categories.put(id, saved);
        return saved;
    }

    /** Removes a category by id. */
    public void deleteById(int id) {
        categories.remove(id);
    }
}
