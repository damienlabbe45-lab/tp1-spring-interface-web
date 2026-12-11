package spring_shop_jpa.web;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import spring_shop_jpa.entities.User;
import spring_shop_jpa.service.UserService;

@Controller
@RequestMapping("/users")
public class UserController extends PaginatorController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String listUsers(@RequestParam(name = "page", defaultValue = "0") int page,
                            Model model) {
        model.addAttribute("usersPage", userService.getUsersByPage(page, size));
        model.addAttribute("size", size);
        return "users";
    }

    @GetMapping("/update_size")
    public String updateUsersSize(@RequestParam(name = "size", defaultValue = "5") int newSize,
                                  @RequestParam(name = "page", defaultValue = "0") int page) {
        setSize(newSize);
        return "redirect:/users?page=" + page;
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("user") User user,
                           BindingResult bindingResult,
                           RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "register";
        }
        try {
            userService.register(user);
            redirectAttributes.addFlashAttribute("userMessage", "Compte créé avec succès.");
            return "redirect:/users";
        } catch (IllegalArgumentException e) {
            bindingResult.rejectValue("email", "duplicate.email", e.getMessage());
            return "register";
        }
    }

    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session,
                        Model model,
                        RedirectAttributes redirectAttributes) {
        User user = userService.authenticate(email, password);
        if (user != null) {
            session.setAttribute("currentUserId", user.getId());
            redirectAttributes.addFlashAttribute("userMessage", "Connexion réussie pour " + email);
            return "redirect:/articles_pag";
        }
        model.addAttribute("loginError", "Email ou mot de passe invalide.");
        return "login";
    }
}
