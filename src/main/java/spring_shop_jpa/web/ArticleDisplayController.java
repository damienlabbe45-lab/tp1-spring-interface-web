package spring_shop_jpa.web;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.util.UriComponentsBuilder;
import spring_shop_jpa.service.ArticleService;

@Controller
public class ArticleDisplayController extends BaseArticleController{

    public ArticleDisplayController(ArticleService articleService) {
        super(articleService);
    }

    @GetMapping("/index")
    public String index(Model model) {
        model.addAttribute("listArticles", articleService.getAllArticles());
        return "articles";
    }

    @GetMapping("/articles_pag")
    public String articlesPag(Model model,
                              HttpSession session,
                              @RequestParam(name = "page", defaultValue = "0") int page,
                              @RequestParam(name = "keyword", required = false, defaultValue = "") String search,
                              @RequestParam(name = "categoryId", required = false) Long categoryId) {
        boolean hasCategory = categoryId != null;
        boolean hasKeyword = !search.isBlank();

        if (hasCategory && hasKeyword) {
            model.addAttribute("listArticles",
                    articleService.getArticlesByCategoryAndKeyword(categoryId, search, page, size));
        } else if (hasCategory) {
            model.addAttribute("listArticles",
                    articleService.getArticlesByCategory(categoryId, page, size));
        } else if (hasKeyword) {
            model.addAttribute("listArticles",
                    articleService.searchArticles(search, page, size));
        } else {
            model.addAttribute("listArticles",
                    articleService.getArticlesByPage(page, size));
        }

        Object currentUserId = session.getAttribute("currentUserId");
        if (currentUserId != null) {
            model.addAttribute("currentUserId", currentUserId);
        }

        model.addAttribute("categories", articleService.getAllCategories());
        model.addAttribute("selectedCategoryId", categoryId);
        model.addAttribute("keyword", search);
        model.addAttribute("size", size);
        return "articles_pag";
    }

    @GetMapping("/update_size")
    public String updateSize(Model model , @RequestParam(name = "size", defaultValue = "5") int size,
                                @RequestParam(name = "keyword" , required =false, defaultValue = "") String search,
                             @RequestParam(name = "categoryId", required = false) Long categoryId){
        setSize(size);
        UriComponentsBuilder url = UriComponentsBuilder.fromPath("/articles_pag")
                .queryParam("keyword", search);
        if (categoryId != null) {
            url.queryParam("categoryId", categoryId);
        }
        return "redirect:" + url.build().toUriString();

    }


}
