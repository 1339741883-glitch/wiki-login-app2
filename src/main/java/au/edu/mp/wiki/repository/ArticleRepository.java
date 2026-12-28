package au.edu.mp.wiki.repository;

import au.edu.mp.wiki.model.Article;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * In-memory store for wiki articles. The service layer calls this repository
 * to read or change the article data; controllers never touch the map here.
 */
@Repository
public class ArticleRepository {

    private final Map<Integer, Article> articles = new LinkedHashMap<>();
    private int nextId = 1;

    public ArticleRepository() {
        // Starter sample articles matching the requirement examples.
        save(new Article(0, "American Revolution",
                "The American Revolution was an ideological and political revolution that "
                        + "occurred in British America between 1765 and 1791. The Americans in the "
                        + "Thirteen Colonies formed independent states that defeated the British in "
                        + "the American Revolutionary War (1775-1783), gaining independence from the "
                        + "British Crown and establishing the United States as the first nation-state "
                        + "founded on Enlightenment principles of liberal democracy.",
                LocalDate.of(2023, 3, 20), 1));
        save(new Article(0, "Ants",
                "Ants are eusocial insects of the family Formicidae and, along with the related "
                        + "wasps and bees, belong to the order Hymenoptera. They live in organised "
                        + "colonies with a queen, workers and soldiers, and communicate using pheromones.",
                LocalDate.of(2023, 4, 2), 2));
        save(new Article(0, "Object-oriented programming",
                "Object-oriented programming (OOP) is a programming paradigm based on the concept of "
                        + "\"objects\", which can contain data and code. The data is stored in fields and "
                        + "the code lives in methods, and objects interact through well-defined messages.",
                LocalDate.of(2023, 5, 11), 3));
    }

    /** All articles sorted newest first so the home page shows recent work. */
    public List<Article> findAll() {
        List<Article> list = new ArrayList<>(articles.values());
        list.sort(Comparator.comparing(Article::createdAt).reversed());
        return list;
    }

    /** Finds the most recent articles up to the requested limit. */
    public List<Article> findRecent(int limit) {
        return findAll().stream().limit(limit).toList();
    }

    /** Finds one article by its id. */
    public Optional<Article> findById(int id) {
        return Optional.ofNullable(articles.get(id));
    }

    /** Lists all articles that belong to one category. */
    public List<Article> findByCategoryId(int categoryId) {
        return articles.values().stream()
                .filter(a -> a.categoryId() == categoryId)
                .sorted(Comparator.comparing(Article::createdAt).reversed())
                .toList();
    }

    /** Creates a new article or updates an existing one. */
    public Article save(Article article) {
        int id = article.id() == 0 ? nextId++ : article.id();
        Article saved = new Article(id, article.title(), article.body(),
                article.createdAt() == null ? LocalDate.now() : article.createdAt(),
                article.categoryId());
        articles.put(id, saved);
        return saved;
    }

    /** Removes an article by id. */
    public void deleteById(int id) {
        articles.remove(id);
    }
}
