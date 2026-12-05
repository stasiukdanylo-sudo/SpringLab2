package controller;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import service.NewsService;

import java.time.LocalDate;

@Controller
@RequestMapping("/news")
public class NewsController {

    private final NewsService newsService;

    public NewsController(NewsService newsService) {
        this.newsService = newsService;
    }

    @GetMapping
    public String listNews(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String keyword,
            Model model
    ) {
        model.addAttribute("newsList", newsService.getNews(category, keyword));
        model.addAttribute("categories", newsService.getAllCategories());
        model.addAttribute("selectedCategory", category == null ? "" : category);
        model.addAttribute("keyword", keyword == null ? "" : keyword);
        model.addAttribute("newsService", newsService);
        model.addAttribute("prototypeInfo", newsService.getPrototypeDebugInfo());
        return "news-list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("categories", newsService.getAllCategories());
        model.addAttribute("today", LocalDate.now());
        return "news-create";
    }

    @PostMapping("/create")
    public String createNews(
            @RequestParam String title,
            @RequestParam String content,
            @RequestParam Long categoryId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate publishDate
    ) {
        newsService.createNews(title, content, categoryId, publishDate);
        return "redirect:/news";
    }
}