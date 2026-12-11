package spring_shop_jpa.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import spring_shop_jpa.service.CartService;

@Controller
@RequestMapping("/cart")
public class CartController extends PaginatorController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping("/{userId}")
    public String viewCart(@PathVariable Long userId, Model model) {
        model.addAttribute("userId", userId);
        model.addAttribute("cartLines", cartService.getLinesWithSubtotal(userId));
        model.addAttribute("cartTotal", cartService.getCartTotal(userId));
        model.addAttribute("itemCount", cartService.getItemCount(userId));
        model.addAttribute("size", size);
        return "cart";
    }

    @GetMapping("/{userId}/update_size")
    public String updateCartSize(@PathVariable Long userId,
                                 @RequestParam(name = "size", defaultValue = "5") int newSize) {
        setSize(newSize);
        return "redirect:/cart/" + userId;
    }

    @PostMapping("/{userId}/add")
    public String addArticle(@PathVariable Long userId,
                             @RequestParam Long articleId,
                             @RequestParam(defaultValue = "1") int quantity,
                             RedirectAttributes redirectAttributes) {
        try {
            cartService.addArticleToCart(userId, articleId, quantity);
            redirectAttributes.addFlashAttribute("cartMessage", "Article ajouté au panier.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/cart/" + userId;
    }

    @PostMapping("/{userId}/items/{cartItemId}/quantity")
    public String updateQuantity(@PathVariable Long userId,
                                 @PathVariable Long cartItemId,
                                 @RequestParam int quantity,
                                 RedirectAttributes redirectAttributes) {
        cartService.updateItemQuantity(cartItemId, quantity);
        redirectAttributes.addFlashAttribute("cartMessage", "Quantité mise à jour.");
        return "redirect:/cart/" + userId;
    }

    @PostMapping("/{userId}/items/{cartItemId}/delete")
    public String removeItem(@PathVariable Long userId,
                             @PathVariable Long cartItemId,
                             RedirectAttributes redirectAttributes) {
        cartService.removeItem(cartItemId);
        redirectAttributes.addFlashAttribute("cartMessage", "Article retiré du panier.");
        return "redirect:/cart/" + userId;
    }

    @PostMapping("/{userId}/clear")
    public String clearCart(@PathVariable Long userId,
                            RedirectAttributes redirectAttributes) {
        cartService.clearCart(userId);
        redirectAttributes.addFlashAttribute("cartMessage", "Panier vidé.");
        return "redirect:/cart/" + userId;
    }
}
