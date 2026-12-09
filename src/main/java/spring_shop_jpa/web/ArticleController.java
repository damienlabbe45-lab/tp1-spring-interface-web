package spring_shop_jpa.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import spring_shop_jpa.service.ArticleService;

@Controller
public class ArticleController {

    private final ArticleService articleService;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    @GetMapping("/index")
    public String index(Model model) {
        model.addAttribute("listArticles", articleService.getAllArticles());
        return "articles";
    }

    @GetMapping("/articles_pag")
    public String articlesPag(Model model, @RequestParam(name = "page", defaultValue = "0") int page,
                              @RequestParam(name = "keyword", required = false , defaultValue = "") String search) {
        if (search.isBlank()) model.addAttribute("listArticles", articleService.getArticlesByPage(page, 5));
        else model.addAttribute("listArticles", articleService.searchArticles(search,page, 2));
        model.addAttribute("keyword", search);
        return "articles_pag";
    }
}
