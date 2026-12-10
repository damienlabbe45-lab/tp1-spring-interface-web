package spring_shop_jpa.web;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import spring_shop_jpa.entities.Article;
import spring_shop_jpa.service.ArticleService;

@Controller
public class ArticleCrudController extends BaseArticleController{

    public ArticleCrudController(ArticleService articleService) {
        super(articleService);
    }

    @PostMapping("/delete")
    public String deleteArticle(@RequestParam("id") Long id,
                                @RequestParam(name = "page", defaultValue = "0") int page,
                                @RequestParam(name = "keyword", defaultValue = "") String keyword,
                                @RequestParam(name = "categoryId", required = false) Long categoryId,
                                RedirectAttributes redirectAttributes) {
        // Dans deleteArticle :
        redirectAttributes.addAttribute("page", page);
        redirectAttributes.addAttribute("keyword", keyword);
        if (categoryId != null) {
            redirectAttributes.addAttribute("categoryId", categoryId);
        }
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

    @GetMapping("/articles/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Article article = articleService.getArticleById(id);
        if (article == null) {
            return "redirect:/articles_pag";
        }
        model.addAttribute("article", article);
        model.addAttribute("categories", articleService.getAllCategories());
        return "update_article";
    }

    @PostMapping("/articles/update")
    public String updateArticle(@Valid @ModelAttribute("article") Article article,
                                BindingResult bindingResult,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", articleService.getAllCategories());
            return "update_article";
        }
        articleService.updateArticle(article);
        redirectAttributes.addFlashAttribute("addMessage", "Article modifié : " + article.getName());
        return "redirect:/articles_pag";
    }
}
