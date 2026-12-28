package au.edu.mp.wiki.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * A single wiki article.
 * Each article points to one category through {@code categoryId}; the body
 * holds the full text shown on the article detail page.
 *
 * @param id         unique article id
 * @param title      heading shown in lists and on the detail page
 * @param body       full article text
 * @param createdAt  date the article was added
 * @param categoryId id of the category this article belongs to
 */
public record Article(int id, String title, String body, LocalDate createdAt, int categoryId) {

    private static final DateTimeFormatter PRETTY =
            DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH);

    /** English-friendly date string shown on the pages. */
    public String formattedDate() {
        return createdAt.format(PRETTY);
    }
}
