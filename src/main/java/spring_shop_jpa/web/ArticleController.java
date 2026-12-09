package spring_shop_jpa.web;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.util.UriComponentsBuilder;
import spring_shop_jpa.entities.Article;
import spring_shop_jpa.service.ArticleService;

@Controller
public class ArticleController extends PaginatorController{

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

    @PostMapping("/delete")
    public String deleteArticle(@RequestParam("id") Long id,
                                @RequestParam(name = "page", defaultValue = "0") int page,
                                @RequestParam(name = "keyword", defaultValue = "") String keyword,
                                RedirectAttributes redirectAttributes) {
        redirectAttributes.addAttribute("page", page);
        redirectAttributes.addAttribute("keyword", keyword);
        String deletedArticle = articleService.deleteArticle(id);

        if (deletedArticle != null) {
            redirectAttributes.addFlashAttribute("deleteMessage", "Article supprimé : " + deletedArticle);
        } else {
            redirectAttributes.addFlashAttribute("deleteMessage",
                    "L'article #" + id + " était déjà supprimé ou introuvable.");
        }
        return "redirect:/articles_pag";
    }

    @GetMapping("/articles/add")
    public String showAddForm(Model model) {
        model.addAttribute("article", new Article());
        model.addAttribute("categories", articleService.getAllCategories());
        return "add_article";
    }

    @PostMapping("/articles/add")
    public String addArticle(@Valid @ModelAttribute("article") Article article,
                             BindingResult bindingResult,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", articleService.getAllCategories());
            return "add_article";
        }
        articleService.addArticle(article);
        redirectAttributes.addFlashAttribute("addMessage", "Article ajouté : " + article.getName());
        return "redirect:/articles_pag";
    }
}
