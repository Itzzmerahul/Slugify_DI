package article.com.mysample.controller;

import article.com.mysample.model.Article;
import article.com.mysample.repository.ArticleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


@WebMvcTest(ArticleController.class)
class ArticleControllerTest {

    ArticleController articleController;

    @MockitoBean
    ArticleRepository articleRepository;

    List<Article> articles = new ArrayList<>();

    @BeforeEach
    void setUp() {
        articleController = new ArticleController(articleRepository);
        articles= List.of(
                new Article(1,"Hello world","welcome to the forst artcile","springboot", LocalDateTime.now())
        );
    }

    @Test
    void returnfindall(){
        Mockito.when(articleRepository.findall()).thenReturn(articles);
        assertEquals(1,articleController.findall().size());
    }

    @Test
    void returnfindbyid(){
        Mockito.when(articleRepository.findbyid(1)).thenReturn(articles.get(0));
        Article article = articleController.findbyid(1);
        assertNotNull(article);

    }
}