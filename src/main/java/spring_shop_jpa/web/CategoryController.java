package spring_shop_jpa.web;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import spring_shop_jpa.entities.Category;
import spring_shop_jpa.service.CategoryService;

@Controller
@RequestMapping("/categories")
public class CategoryController extends PaginatorController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public String listCategories(@RequestParam(name = "page", defaultValue = "0") int page,
                                 Model model) {
        model.addAttribute("categoriesPage", categoryService.getCategoriesByPage(page, size));
        model.addAttribute("newCategory", new Category());
        model.addAttribute("size", size);
        return "categories";
    }

    @GetMapping("/update_size")
    public String updateCategoriesSize(@RequestParam(name = "size", defaultValue = "5") int newSize,
                                       @RequestParam(name = "page", defaultValue = "0") int page) {
        setSize(newSize);
        return "redirect:/categories?page=" + page;
    }

    @PostMapping("/add")
    public String addCategory(@Valid @ModelAttribute("newCategory") Category category,
                              BindingResult bindingResult,
                              Model model,
                              RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("categoriesPage", categoryService.getCategoriesByPage(0, size));
            model.addAttribute("size", size);
            return "categories";
        }
        categoryService.addCategory(category.getName());
        redirectAttributes.addFlashAttribute("categoryMessage", "Catégorie ajoutée : " + category.getName());
        return "redirect:/categories";
    }

    @PostMapping("/delete")
    public String deleteCategory(@RequestParam("id") Long id,
                                 RedirectAttributes redirectAttributes) {
        categoryService.deleteCategory(id);
        redirectAttributes.addFlashAttribute("categoryMessage", "Catégorie supprimée.");
        return "redirect:/categories";
    }
}