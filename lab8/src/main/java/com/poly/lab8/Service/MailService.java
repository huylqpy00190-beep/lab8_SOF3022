package com.poly.lab8.Service;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public interface MailService {
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Mail {
        @Builder.Default
        private String from = "WebShop <poly@fpt.edu.vn>";
        private String to, cc, bcc, subject, body, filenames;
    }
    void send(Mail mail);
    default void send(String to, String subject, String body) {
        this.send(Mail.builder().to(to).subject(subject).body(body).build());
    }
    // Bổ sung cho bài 2
    void push(Mail mail);
    default void push(String to, String subject, String body) {
        this.push(Mail.builder().to(to).subject(subject).body(body).build());
    }
}