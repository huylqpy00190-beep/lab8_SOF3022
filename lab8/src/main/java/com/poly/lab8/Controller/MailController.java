package com.poly.lab8.Controller;

import com.poly.lab8.Service.MailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MailController {
    @Autowired
    MailService mailService;

    @GetMapping("/mail/form")
    public String index() {
        return "mail/form";
    }

    @PostMapping("/mail/send")
    public String send(Model model,
                       @RequestParam("to") String to,
                       @RequestParam("subject") String subject,
                       @RequestParam("body") String body) {

        // Sử dụng push để đưa vào hàng đợi (Bài 2)
        mailService.push(to, subject, body);

        model.addAttribute("message", "Email đã được xếp vào hàng đợi!");
        return "mail/form";
    }
}