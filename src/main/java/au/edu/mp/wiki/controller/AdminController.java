package au.edu.mp.wiki.controller;

import au.edu.mp.wiki.model.Article;
import au.edu.mp.wiki.service.ArticleService;
import au.edu.mp.wiki.service.CategoryService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

/**
 * Admin-only console for the article CRUD workflow and category management.
 * Every method here checks the session first; a visitor who is not signed in
 * is bounced back to the login page.
 */
@Controller
public class AdminController {

    private final ArticleService articleService;
    private final CategoryService categoryService;

    public AdminController(ArticleService articleService, CategoryService categoryService) {
        this.articleService = articleService;
        this.categoryService = categoryService;
    }

    /** Shared session guard: returns true only when someone is signed in. */
    private boolean notLoggedIn(HttpSession session) {
        return session.getAttribute(LoginController.SESSION_USER) == null;
    }

    // ---- Article management ----

    /** Admin overview listing every article with Edit / Delete links. */
    @GetMapping("/admin/articles")
    public String adminArticles(HttpSession session, Model model) {
        if (notLoggedIn(session)) {
            return "redirect:/login";
        }
        model.addAttribute("loggedInUser", session.getAttribute(LoginController.SESSION_USER));
        model.addAttribute("articles", articleService.listAll());
        model.addAttribute("categories", categoryService.listAll());
        return "admin/articles";
    }

    /** Blank form for creating a new article. */
    @GetMapping("/admin/articles/new")
    public String newArticle(HttpSession session, Model model) {
        if (notLoggedIn(session)) {
            return "redirect:/login";
        }
        model.addAttribute("loggedInUser", session.getAttribute(LoginController.SESSION_USER));
        model.addAttribute("categories", categoryService.listAll());
        model.addAttribute("article", Optional.empty());
        return "admin/article-form";
    }

    /** Form pre-filled for editing an existing article. */
    @GetMapping("/admin/articles/edit/{id}")
    public String editArticle(@PathVariable int id, HttpSession session, Model model) {
        if (notLoggedIn(session)) {
            return "redirect:/login";
        }
        var article = articleService.getById(id);
        if (article.isEmpty()) {
            return "redirect:/admin/articles";
        }
        model.addAttribute("loggedInUser", session.getAttribute(LoginController.SESSION_USER));
        model.addAttribute("categories", categoryService.listAll());
        model.addAttribute("article", article);
        return "admin/article-form";
    }

    /** Saves either a new article or the edited version. */
    @PostMapping("/admin/articles/save")
    public String saveArticle(@RequestParam(required = false) Integer id,
                              @RequestParam String title,
                              @RequestParam String body,
                              @RequestParam int categoryId,
                              HttpSession session,
                              Model model) {
        if (notLoggedIn(session)) {
            return "redirect:/login";
        }
        boolean saved = (id == null)
                ? articleService.create(title, body, categoryId)
                : articleService.update(id, title, body, categoryId);

        if (!saved) {
            // Re-show the form with an error message when input is invalid.
            model.addAttribute("loggedInUser", session.getAttribute(LoginController.SESSION_USER));
            model.addAttribute("categories", categoryService.listAll());
            model.addAttribute("error", "Title and body are required, and a category must be chosen.");
            model.addAttribute("article", articleService.getById(id == null ? -1 : id));
            return "admin/article-form";
        }
        return "redirect:/admin/articles";
    }

    /** Delete confirmation page before anything is removed. */
    @GetMapping("/admin/articles/delete/{id}")
    public String confirmDelete(@PathVariable int id, HttpSession session, Model model) {
        if (notLoggedIn(session)) {
            return "redirect:/login";
        }
        var article = articleService.getById(id);
        if (article.isEmpty()) {
            return "redirect:/admin/articles";
        }
        model.addAttribute("loggedInUser", session.getAttribute(LoginController.SESSION_USER));
        model.addAttribute("article", article.get());
        return "admin/article-confirm-delete";
    }

    /** Performs the actual deletion after the admin confirms. */
    @PostMapping("/admin/articles/delete/{id}")
    public String deleteArticle(@PathVariable int id, HttpSession session) {
        if (notLoggedIn(session)) {
            return "redirect:/login";
        }
        articleService.delete(id);
        return "redirect:/admin/articles";
    }

    // ---- Category management ----

    /** Admin page that lists categories and offers a create-category form. */
    @GetMapping("/admin/categories")
    public String adminCategories(HttpSession session, Model model) {
        if (notLoggedIn(session)) {
            return "redirect:/login";
        }
        var categories = categoryService.listAll();
        java.util.Map<Integer, Long> articleCounts = new java.util.HashMap<>();
        for (var category : categories) {
            articleCounts.put(category.id(), categoryService.countArticles(category.id()));
        }
        model.addAttribute("loggedInUser", session.getAttribute(LoginController.SESSION_USER));
        model.addAttribute("categories", categories);
        model.addAttribute("articleCounts", articleCounts);
        return "admin/categories";
    }

    /** Saves a newly created category. */
    @PostMapping("/admin/categories/save")
    public String saveCategory(@RequestParam String name,
                                @RequestParam(required = false) String description,
                                HttpSession session) {
        if (notLoggedIn(session)) {
            return "redirect:/login";
        }
        categoryService.create(name, description);
        return "redirect:/admin/categories";
    }

    /** Delete confirmation page for a category. */
    @GetMapping("/admin/categories/delete/{id}")
    public String confirmDeleteCategory(@PathVariable int id, HttpSession session, Model model) {
        if (notLoggedIn(session)) {
            return "redirect:/login";
        }
        var category = categoryService.getById(id);
        if (category.isEmpty()) {
            return "redirect:/admin/categories";
        }
        model.addAttribute("loggedInUser", session.getAttribute(LoginController.SESSION_USER));
        model.addAttribute("category", category.get());
        model.addAttribute("articleCount", categoryService.countArticles(id));
        return "admin/category-confirm-delete";
    }

    /** Performs the category deletion after the admin confirms. */
    @PostMapping("/admin/categories/delete/{id}")
    public String deleteCategory(@PathVariable int id, HttpSession session) {
        if (notLoggedIn(session)) {
            return "redirect:/login";
        }
        categoryService.delete(id);
        return "redirect:/admin/categories";
    }
}
