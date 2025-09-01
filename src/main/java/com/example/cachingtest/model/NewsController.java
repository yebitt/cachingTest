package com.example.cachingtest.model;

import com.example.cachingtest.model.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class NewsController {

    private final NewsService newsService;

    // V1 : RedisCacheManager를 이용한 자동 캐싱
    @GetMapping("/hello")
    public void getLikes() {
        newsService.setValue();
    }


    // V2 : Redis를 직접 확인 후 캐싱
}
