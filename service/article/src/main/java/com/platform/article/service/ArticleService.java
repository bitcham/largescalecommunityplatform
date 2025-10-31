package com.platform.article.service;

import com.platform.article.entity.Article;
import com.platform.article.repository.ArticleRepository;
import com.platform.article.service.request.ArticleCreateRequest;
import com.platform.article.service.request.ArticleUpdateRequest;
import com.platform.article.service.response.ArticleResponse;
import com.platform.common.snowflake.Snowflake;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ArticleService {
    private final Snowflake snowflake = new Snowflake();
    private final ArticleRepository articleRepository;

    @Transactional
    public ArticleResponse create(ArticleCreateRequest request){
        Article article = articleRepository.save(Article.create(
                snowflake.nextId(), request.title(), request.content(), request.boardId(), request.writerId()
        ));
        return ArticleResponse.from(article);
    }

    @Transactional
    public ArticleResponse update(Long articleId, ArticleUpdateRequest request){
        Article article = articleRepository.findById(articleId).orElseThrow();
        article.update(request.title(), request.content());
        return  ArticleResponse.from(article);
    }

    public ArticleResponse read(Long articleId){
        return  ArticleResponse.from(articleRepository.findById(articleId).orElseThrow());
    }

    @Transactional
    public void delete(Long articleId){
        articleRepository.deleteById(articleId);
    }
}
