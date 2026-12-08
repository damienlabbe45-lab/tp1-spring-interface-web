package spring_shop_jpa.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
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
}
