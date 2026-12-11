package spring_shop_jpa.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import spring_shop_jpa.entities.Order;
import spring_shop_jpa.service.OrderService;

@Controller
@RequestMapping("/orders")
public class OrderController extends PaginatorController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/user/{userId}")
    public String userOrders(@PathVariable Long userId, Model model) {
        model.addAttribute("userId", userId);
        model.addAttribute("orders", orderService.getUserOrders(userId));
        model.addAttribute("historyLines", orderService.getUserHistory(userId));
        model.addAttribute("totalSpent", orderService.getUserTotalSpent(userId));
        model.addAttribute("size", size);
        return "orders";
    }

    @GetMapping("/user/{userId}/update_size")
    public String updateOrdersSize(@PathVariable Long userId,
                                   @RequestParam(name = "size", defaultValue = "5") int newSize) {
        setSize(newSize);
        return "redirect:/orders/user/" + userId;
    }

    @PostMapping("/user/{userId}/create")
    public String createOrder(@PathVariable Long userId, RedirectAttributes redirectAttributes) {
        try {
            Order order = orderService.createOrder(userId);
            redirectAttributes.addFlashAttribute("orderMessage", "Commande #" + order.getId() + " créée.");
        } catch (IllegalStateException | IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/orders/user/" + userId;
    }

    @PostMapping("/{orderId}/validate")
    public String validateOrder(@PathVariable Long orderId,
                                @RequestParam Long userId,
                                RedirectAttributes redirectAttributes) {
        try {
            orderService.validateOrder(orderId);
            redirectAttributes.addFlashAttribute("orderMessage", "Commande #" + orderId + " validée et archivée.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/orders/user/" + userId;
    }

    @GetMapping("/{orderId}/details")
    public String orderDetails(@PathVariable Long orderId, Model model) {
        model.addAttribute("orderId", orderId);
        model.addAttribute("lines", orderService.getOrderHistoryLines(orderId));
        model.addAttribute("orderTotal", orderService.getOrderTotal(orderId));
        return "order_details";
    }
}
