package com.vtuberfansite.api.news;

import com.vtuberfansite.service.news.NewsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/news")
public class NewsController {

    private final NewsService newsService;

    public NewsController(NewsService newsService) {
        this.newsService = newsService;
    }

    @GetMapping
    public String getNews() {
        return newsService.getNews();
    }
}
