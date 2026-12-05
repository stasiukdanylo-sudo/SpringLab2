package model;

import java.time.LocalDate;

public class News {
    private Long id;
    private String title;
    private String content;
    private Category category;
    private LocalDate publishDate;

    public News() {
    }

    public News(Long id, String title, String content, Category category, LocalDate publishDate) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.category = category;
        this.publishDate = publishDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public LocalDate getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(LocalDate publishDate) {
        this.publishDate = publishDate;
    }
}