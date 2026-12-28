package au.edu.mp.wiki.service;

import au.edu.mp.wiki.model.Category;
import au.edu.mp.wiki.repository.ArticleRepository;
import au.edu.mp.wiki.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Business rules for categories: lists, lookup and creation. The controller
 * calls this service rather than talking to the repository directly.
 */
@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final ArticleRepository articleRepository;

    public CategoryService(CategoryRepository categoryRepository, ArticleRepository articleRepository) {
        this.categoryRepository = categoryRepository;
        this.articleRepository = articleRepository;
    }

    /** All categories for the categories page. */
    public List<Category> listAll() {
        return categoryRepository.findAll();
    }

    /** Finds one category by id. */
    public Optional<Category> getById(int id) {
        return categoryRepository.findById(id);
    }

    /**
     * Creates a category after checking that the name is not blank.
     *
     * @return true when the category was saved, false for invalid input
     */
    public boolean create(String name, String description) {
        if (name == null || name.isBlank()) {
            return false;
        }
        categoryRepository.save(new Category(0, name.trim(),
                description == null ? "" : description.trim()));
        return true;
    }

    /**
     * Removes a category. A category that still has articles attached cannot
     * be deleted, so those articles are not left pointing at a missing group.
     *
     * @return true when the category was deleted, false when it still has articles
     */
    public boolean delete(int id) {
        if (articleRepository.findByCategoryId(id).isEmpty()) {
            categoryRepository.deleteById(id);
            return true;
        }
        return false;
    }

    /** Counts how many articles sit under a category. */
    public long countArticles(int categoryId) {
        return articleRepository.findByCategoryId(categoryId).size();
    }
}
