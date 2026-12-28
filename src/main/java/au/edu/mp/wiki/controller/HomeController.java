package au.edu.mp.wiki.controller;

import au.edu.mp.wiki.model.Category;
import au.edu.mp.wiki.service.ArticleService;
import au.edu.mp.wiki.service.CategoryService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

/**
 * Public pages anyone can view: the home page with recent articles, the full
 * article list and a single article detail page.
 */
@Controller
public class HomeController {

    private final ArticleService articleService;
    private final CategoryService categoryService;

    public HomeController(ArticleService articleService, CategoryService categoryService) {
        this.articleService = articleService;
        this.categoryService = categoryService;
    }

    /** Home page: preview of the most recent articles. */
    @GetMapping("/home")
    public String home(HttpSession session, Model model) {
        model.addAttribute("loggedInUser", session.getAttribute(LoginController.SESSION_USER));
        model.addAttribute("recentArticles", articleService.listRecent(6));
        model.addAttribute("categories", categoryService.listAll());
        return "home";
    }

    /** Full list of articles. */
    @GetMapping("/articles")
    public String articles(HttpSession session, Model model) {
        model.addAttribute("loggedInUser", session.getAttribute(LoginController.SESSION_USER));
        model.addAttribute("articles", articleService.listAll());
        model.addAttribute("categories", categoryService.listAll());
        return "articles";
    }

    /** Single article detail page; the category name links to its group. */
    @GetMapping("/article/{id}")
    public String article(@PathVariable int id, HttpSession session, Model model) {
        var article = articleService.getById(id);
        if (article.isEmpty()) {
            return "redirect:/articles";
        }
        Category category = categoryService.getById(article.get().categoryId()).orElse(null);
        model.addAttribute("loggedInUser", session.getAttribute(LoginController.SESSION_USER));
        model.addAttribute("article", article.get());
        model.addAttribute("category", category);
        return "article";
    }
}
