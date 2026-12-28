package au.edu.mp.wiki.service;

import au.edu.mp.wiki.model.Article;
import au.edu.mp.wiki.repository.ArticleRepository;
import au.edu.mp.wiki.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Business rules for articles: the full CRUD workflow (create, read, update,
 * delete) and the short preview shown on the home page.
 */
@Service
public class ArticleService {

    private static final int PREVIEW_LIMIT = 140;

    private final ArticleRepository articleRepository;
    private final CategoryRepository categoryRepository;

    public ArticleService(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
    }

    /** All articles for the articles page and admin console. */
    public List<Article> listAll() {
        return articleRepository.findAll();
    }

    /** Recent articles shown on the home page. */
    public List<Article> listRecent(int limit) {
        return articleRepository.findRecent(limit);
    }

    /** Finds one article by id. */
    public Optional<Article> getById(int id) {
        return articleRepository.findById(id);
    }

    /** Articles that belong to one category. */
    public List<Article> listByCategory(int categoryId) {
        return articleRepository.findByCategoryId(categoryId);
    }

    /**
     * Checks the input and saves a new article.
     *
     * @return true when the article was saved, false for invalid input
     */
    public boolean create(String title, String body, int categoryId) {
        if (!isValid(title, body, categoryId)) {
            return false;
        }
        articleRepository.save(new Article(0, title.trim(), body.trim(), LocalDate.now(), categoryId));
        return true;
    }

    /** Checks the input and updates an existing article. */
    public boolean update(int id, String title, String body, int categoryId) {
        if (!isValid(title, body, categoryId)) {
            return false;
        }
        Optional<Article> existing = articleRepository.findById(id);
        if (existing.isEmpty()) {
            return false;
        }
        Article old = existing.get();
        articleRepository.save(new Article(id, title.trim(), body.trim(), old.createdAt(), categoryId));
        return true;
    }

    /** Deletes an article by id. */
    public void delete(int id) {
        articleRepository.deleteById(id);
    }

    /** Reusable input validation used by both create and update. */
    private boolean isValid(String title, String body, int categoryId) {
        if (title == null || title.isBlank() || body == null || body.isBlank()) {
            return false;
        }
        return categoryRepository.findById(categoryId).isPresent();
    }

    /**
     * Trims the body down to a short preview (around 120-150 characters) for
     * the home page and article lists.
     */
    public String preview(String body) {
        if (body == null) {
            return "";
        }
        String clean = body.strip();
        if (clean.length() <= PREVIEW_LIMIT) {
            return clean;
        }
        return clean.substring(0, PREVIEW_LIMIT) + "…";
    }
}
