package au.edu.mp.wiki.controller;

import au.edu.mp.wiki.service.ArticleService;
import au.edu.mp.wiki.service.CategoryService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Public category pages: list every topic group and show the articles inside
 * one chosen category.
 */
@Controller
public class CategoryController {

    private final CategoryService categoryService;
    private final ArticleService articleService;

    public CategoryController(CategoryService categoryService, ArticleService articleService) {
        this.categoryService = categoryService;
        this.articleService = articleService;
    }

    /** All categories overview. */
    @GetMapping("/categories")
    public String categories(HttpSession session, Model model) {
        model.addAttribute("loggedInUser", session.getAttribute(LoginController.SESSION_USER));
        model.addAttribute("categories", categoryService.listAll());
        return "categories";
    }

    /** Articles that belong to one category. */
    @GetMapping("/category/{id}")
    public String category(@PathVariable int id, HttpSession session, Model model) {
        var category = categoryService.getById(id);
        if (category.isEmpty()) {
            return "redirect:/categories";
        }
        model.addAttribute("loggedInUser", session.getAttribute(LoginController.SESSION_USER));
        model.addAttribute("category", category.get());
        model.addAttribute("articles", articleService.listByCategory(id));
        return "category";
    }
}
