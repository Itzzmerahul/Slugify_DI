package article.com.mysample.model;

import java.time.LocalDateTime;

public record Article(
        Integer id,
        String title,
        String content,
        String slug,
        LocalDateTime date
) {


}
