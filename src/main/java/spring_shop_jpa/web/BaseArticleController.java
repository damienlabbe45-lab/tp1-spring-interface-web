package spring_shop_jpa.web;

import spring_shop_jpa.service.ArticleService;

public class BaseArticleController extends PaginatorController{

    protected final ArticleService articleService;

    public BaseArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }
}
