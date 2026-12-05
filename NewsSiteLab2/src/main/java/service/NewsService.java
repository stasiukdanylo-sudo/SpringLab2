package service;

import model.Category;
import model.News;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repository.NewsRepository;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
public class NewsService {

    private final NewsRepository newsRepository;

    private DateTimeFormatter dateFormatter;

    @Autowired
    private ObjectProvider<RequestAuditHelper> auditHelperProvider;

    @Autowired
    public NewsService(NewsRepository newsRepository) {
        this.newsRepository = newsRepository;
    }

    @Autowired
    public void setDateFormatter(DateTimeFormatter dateFormatter) {
        this.dateFormatter = dateFormatter;
    }

    public List<News> getNews(String categoryName, String keyword) {
        return newsRepository.findAll().stream()
                .filter(n -> categoryName == null || categoryName.isBlank()
                        || (n.getCategory() != null && n.getCategory().getName().equalsIgnoreCase(categoryName.trim())))
                .filter(n -> keyword == null || keyword.isBlank()
                        || (n.getTitle() != null && n.getTitle().toLowerCase(Locale.ROOT).contains(keyword.toLowerCase(Locale.ROOT)))
                        || (n.getContent() != null && n.getContent().toLowerCase(Locale.ROOT).contains(keyword.toLowerCase(Locale.ROOT))))
                .collect(Collectors.toList());
    }

    public List<Category> getAllCategories() {
        return newsRepository.findAllCategories();
    }

    public void createNews(String title, String content, Long categoryId, LocalDate publishDate) {
        Category category = newsRepository.findCategoryById(categoryId);
        if (category == null) {
            throw new IllegalArgumentException("Категорію не знайдено");
        }
        LocalDate date = (publishDate != null) ? publishDate : LocalDate.now();
        newsRepository.save(new News(null, title, content, category, date));
    }

    public String formatDate(LocalDate date) {
        return date != null ? date.format(dateFormatter) : "";
    }

    public String getPrototypeDebugInfo() {
        RequestAuditHelper helper = auditHelperProvider.getObject();
        return "Prototype bean ID: " + helper.getInstanceId();
    }
}