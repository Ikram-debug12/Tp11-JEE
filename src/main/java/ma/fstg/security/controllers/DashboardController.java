package ma.fstg.security.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {


    @GetMapping("/home")
    public String home() {
        return "home";
    }

    // Page de login personnalisée
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // Dashboard réservé aux admins
    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model) {
        model.addAttribute("message", "Bienvenue sur le tableau de bord Admin !");
        return "admin_dashboard";
    }

    // Dashboard réservé aux utilisateurs
    @GetMapping("/user/dashboard")
    public String userDashboard(Model model) {
        model.addAttribute("message", "Bienvenue sur le tableau de bord Utilisateur !");
        return "user_dashboard";
    }
}