package repository;

import model.Category;
import model.News;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryNewsRepository implements NewsRepository {

    private final List<Category> categories = new ArrayList<>();
    private final List<News> newsList = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public InMemoryNewsRepository() {
        Category sport = new Category(1L, "Спорт");
        Category tech = new Category(2L, "Технології");
        Category world = new Category(3L, "Світ");
        categories.addAll(List.of(sport, tech, world));

        save(new News(
                null,
                "Перемога збірної у фіналі",
                "Команда здобула впевнену перемогу з рахунком 3:1.",
                sport,
                LocalDate.now().minusDays(1)
        ));
        save(new News(
                null,
                "Вихід нової версії Spring Boot",
                "Оновлення принесло покращення продуктивності та підтримку нових JDK.",
                tech,
                LocalDate.now()
        ));
        save(new News(
                null,
                "Марафон у Києві",
                "У забігу взяли участь понад п'ять тисяч бігунів.",
                sport,
                LocalDate.now()
        ));
    }

    @Override
    public List<News> findAll() {
        return new ArrayList<>(newsList);
    }

    @Override
    public List<Category> findAllCategories() {
        return new ArrayList<>(categories);
    }

    @Override
    public Category findCategoryById(Long id) {
        return categories.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void save(News news) {
        if (news.getId() == null) {
            news.setId(idGenerator.getAndIncrement());
        }
        newsList.add(news);
    }
}