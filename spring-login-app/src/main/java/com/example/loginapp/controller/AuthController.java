package com.example.loginapp.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.constraints.NotBlank;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    @Value("${app.login.username}")
    private String configuredUsername;

    @Value("${app.login.password}")
    private String configuredPassword;

    @GetMapping("/")
    public String home(HttpSession session) {
        return session.getAttribute("loggedInUser") != null ? "redirect:/dashboard" : "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        @RequestParam(defaultValue = "false") boolean rememberMe,
                        HttpSession session,
                        Model model) {
        if (username.equals(configuredUsername) && password.equals(configuredPassword)) {
            session.setAttribute("loggedInUser", username);
            // A longer session timeout when Remember Me is selected.
            session.setMaxInactiveInterval(rememberMe ? 7 * 24 * 60 * 60 : 30 * 60);
            return "redirect:/dashboard";
        }
        model.addAttribute("error", "Incorrect username or password. Please try again.");
        model.addAttribute("enteredUsername", username);
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        Object username = session.getAttribute("loggedInUser");
        if (username == null) return "redirect:/";
        model.addAttribute("username", username);
        return "dashboard";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/?logout";
    }
}
