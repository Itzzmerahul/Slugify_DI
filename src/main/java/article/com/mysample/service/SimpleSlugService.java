package article.com.mysample.service;

import org.springframework.stereotype.Service;

@Service
public class SimpleSlugService implements SlugService{


    @Override
    public String slugify(String input){
        return input
                .toLowerCase()
                .replaceAll("[^a-zA-z0-9 ]","")
                .replaceAll("","-");
    }
}
