package spring_shop_jpa.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.util.UriComponentsBuilder;
import spring_shop_jpa.service.ArticleService;

@Controller
public class ArticleDisplayController extends PaginatorController{

    protected final ArticleService articleService;

    public ArticleDisplayController(ArticleService articleService) {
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
        if (search.isBlank()) model.addAttribute("listArticles", articleService.getArticlesByPage(page, size));
        else model.addAttribute("listArticles", articleService.searchArticles(search,page, size));
        model.addAttribute("keyword", search);
        model.addAttribute("size", size);
        return "articles_pag";
    }

    @GetMapping("/update_size")
    protected String updateSize(Model model , @RequestParam(name = "size", defaultValue = "5") int size,
                                @RequestParam(name = "keyword" , required =false, defaultValue = "") String search){
        setSize(size);
        String url = UriComponentsBuilder.fromPath("/articles_pag")
                .queryParam("keyword", search)
                .build()
                .toUriString();
        return "redirect:" + url;

    }

}
