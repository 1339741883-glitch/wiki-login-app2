package au.edu.mp.wiki;

import au.edu.mp.wiki.repository.ArticleRepository;
import au.edu.mp.wiki.repository.CategoryRepository;
import au.edu.mp.wiki.service.ArticleService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests article creation validation and the short preview truncation.
 */
class ArticleServiceTest {

    private ArticleService articleService;

    @BeforeEach
    void setUp() {
        CategoryRepository categoryRepository = new CategoryRepository();
        articleService = new ArticleService(new ArticleRepository(), categoryRepository);
    }

    @Test
    void validArticleIsCreated() {
        boolean saved = articleService.create("Test title", "Some body text.", 1);
        assertTrue(saved);
        assertEquals(4, articleService.listAll().size());
    }

    @Test
    void blankTitleIsRejected() {
        assertFalse(articleService.create("   ", "Some body.", 1));
    }

    @Test
    void blankBodyIsRejected() {
        assertFalse(articleService.create("Title", "  ", 1));
    }

    @Test
    void previewTrimsLongText() {
        String longBody = "a".repeat(200);
        String preview = articleService.preview(longBody);
        assertTrue(preview.length() <= 141);
    }
}
