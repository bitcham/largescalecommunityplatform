package com.platform.article.api;

import com.platform.article.service.response.ArticleResponse;
import org.junit.jupiter.api.Test;
import org.springframework.web.client.RestClient;

public class ArticleApiTest {
    RestClient restClient = RestClient.create("http://localhost:9000");

    @Test
    void createTest(){
        ArticleResponse response = create(new ArticleCreateRequest(
                "Hi", "My content", 1L, 1L
        ));
        System.out.println("response = " + response);
    }

    @Test
    void readTest(){
        ArticleResponse response = read(242626943118909440L);
        System.out.println("response = " + response);
    }

    @Test
    void updateTest(){
        ArticleResponse response = update(242626943118909440L,
                new ArticleUpdateRequest(
                        "Hi2", "My Content2"
                ));
        System.out.println("response = " + response);
    }

    @Test
    void deleteTest(){
        restClient.delete()
                .uri("/v1/articles/{articleId}", 242626943118909440L)
                .retrieve()
                .toBodilessEntity();
    }


    ArticleResponse read(Long articleId){
        return restClient.get()
                .uri("/v1/articles/{articleId}", articleId)
                .retrieve()
                .body(ArticleResponse.class);
    }

    ArticleResponse update(Long articleId, ArticleUpdateRequest request){
        return restClient.put()
                .uri("/v1/articles/{articleId}", articleId)
                .body(request)
                .retrieve()
                .body(ArticleResponse.class);
    }

    ArticleResponse create(ArticleCreateRequest request){
        return restClient.post()
                .uri("/v1/articles")
                .body(request)
                .retrieve()
                .body(ArticleResponse.class);
    }

    record ArticleCreateRequest(
            String title,
            String content,
            Long writerId,
            Long boardId
    ) {
    }

   record ArticleUpdateRequest(
            String title,
            String content
    ) {
    }
}
