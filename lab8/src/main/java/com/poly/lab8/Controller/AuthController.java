package com.poly.lab8.Controller;

import com.poly.lab8.Service.AccountService;
import com.poly.lab8.entity.Account;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {
    @Autowired
    AccountService accountService;
    @Autowired
    HttpSession session;

    @GetMapping("/auth/login")
    public String loginForm(Model model) {
        return "auth/login";
    }

    @PostMapping("/auth/login")
    public String loginProcess(Model model,
                               @RequestParam("username") String username,
                               @RequestParam("password") String password) {
        Account user = accountService.findById(username);

        if (user != null && user.getPassword().equals(password)) {
            session.setAttribute("user", user);

            // Lấy lại URI đã lưu trước khi bị ép đăng nhập
            String securityUri = (String) session.getAttribute("securityUri");
            if (securityUri != null) {
                session.removeAttribute("securityUri"); // Xóa sau khi dùng xong
                return "redirect:" + securityUri;
            }
            return "mail/form"; // Hoặc trang mặc định
        }
        return "auth/login";
    }

    @RequestMapping("/auth/logout")
    public String logout() {
        session.removeAttribute("user");
        return "redirect:/auth/login";
    }
}
