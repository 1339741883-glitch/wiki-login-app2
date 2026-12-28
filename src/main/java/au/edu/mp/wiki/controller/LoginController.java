package au.edu.mp.wiki.controller;

import au.edu.mp.wiki.model.Admin;
import au.edu.mp.wiki.service.LoginService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Handles the sign-in page, login submission and logout. Once logged in the
 * username is kept in the session so the admin stays signed in while moving
 * between pages.
 */
@Controller
public class LoginController {

    /** Session key that stores the signed-in admin's username. */
    public static final String SESSION_USER = "loggedInUser";

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/home";
    }

    @GetMapping("/login")
    public String showLogin(@RequestParam(name = "invalid", required = false) String invalid,
                            Model model) {
        model.addAttribute("showError", invalid != null);
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          HttpSession session) {
        var admin = loginService.signIn(username, password);
        if (admin.isPresent()) {
            session.setAttribute(SESSION_USER, admin.get().username());
            return "redirect:/admin/articles";
        }
        return "redirect:/login?invalid=1";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/home";
    }
}
