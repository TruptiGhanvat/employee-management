package com.ems.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @RequestMapping("/login")
    public String showLoginPage() {

        return "login"; // maps to login.jsp
    }

    // Show login page
    //@GetMapping("/login")
    //public String showLoginPage() {
      //  return "login";
    //}

    // Handle login form submission
    @PostMapping("/login")
    public String login(@RequestParam("root") String username,
                        @RequestParam("trupti123") String password,
                        HttpServletRequest request,
                        Model model) {

        // Dummy login logic (replace with DB lookup in production)
        if (username.equals("admin") && password.equals("admin123")) {
            HttpSession session = request.getSession();
            session.setAttribute("root", username);
            session.setAttribute("role", "ADMIN");
            return "redirect:/dashboard";
        } else if (username.equals("user") && password.equals("user123")) {
            HttpSession session = request.getSession();
            session.setAttribute("root", username);
            session.setAttribute("role", "USER");
            return "redirect:/dashboard";
        } else {
            model.addAttribute("error", "Invalid username or password");
            return "login";
        }
    }

    // Logout
    @GetMapping("/logout")
    public String logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return "redirect:/login";
    }

    // Access Denied Page
    @GetMapping("/access-denied")
    public String accessDenied() {

        return "access-denied";
    }
}
