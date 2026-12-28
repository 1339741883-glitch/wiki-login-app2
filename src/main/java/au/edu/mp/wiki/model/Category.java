package au.edu.mp.wiki.model;

/**
 * A topic group that holds many articles. One article belongs to only one
 * category, while a category can contain many articles (one-to-many).
 *
 * @param id          unique category id
 * @param name        display name shown on the categories page
 * @param description short explanation of the topic
 */
public record Category(int id, String name, String description) {
}
