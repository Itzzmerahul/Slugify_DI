package article.com.mysample.repository;

import article.com.mysample.model.Article;
import article.com.mysample.service.SimpleSlugService;
import article.com.mysample.service.SlugService;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ArticleRepository {

    private final SlugService slugService;
    private List<Article> articles;

    public ArticleRepository(SlugService slugService){
        this.slugService = slugService;
        articles = List.of(
                new Article(1,"Hello world","welcome to the forst artcile",slugService.slugify("springboot"), LocalDateTime.now()),
                new Article(2,"Hello world 1","hey there",slugService.slugify("spring hello") , LocalDateTime.now()),
                new Article(3,"Hello world 2","yo there",slugService.slugify("spring now"), LocalDateTime.now())
        );
    }

    public List<Article> findall(){
        return articles;
    }

    public Article findbyid(Integer id){
        return articles.stream().filter(c->c.id().equals(id)).findFirst().orElse(null);
    }
}
