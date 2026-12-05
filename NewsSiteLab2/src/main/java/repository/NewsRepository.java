package repository;

import model.Category;
import model.News;

import java.util.List;

public interface NewsRepository {
    List<News> findAll();

    List<Category> findAllCategories();

    Category findCategoryById(Long id);

    void save(News news);
}