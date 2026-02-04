package com.poly.lab8.ServiceImpl;

import com.poly.lab8.Service.MailService;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Service("mailService")
public class MailServiceImpl implements MailService {
    @Autowired
    JavaMailSender mailSender;

    // Hàng đợi chứa các email chờ gửi
    List<Mail> queue = new ArrayList<>();

    @Override
    public void push(Mail mail) {
        queue.add(mail);
    }

    // Tự động chạy mỗi 0.5 giây để kiểm tra và gửi mail trong hàng đợi
    @Scheduled(fixedDelay = 500)
    public void run() {
        while (!queue.isEmpty()) {
            Mail mail = queue.remove(0);
            try {
                this.send(mail); // Gọi phương thức send đã viết ở Bài 1
                System.out.println("Email sent to: " + mail.getTo());
            } catch (Exception e) {
                System.out.println("Error sending email to: " + mail.getTo());
                e.printStackTrace();
            }
        }
    }

    @Override
    public void send(Mail mail) {
        try {
            // 1. Tạo Mail
            MimeMessage message = mailSender.createMimeMessage();

            // 2. Tạo đối tượng hỗ trợ ghi nội dung Mail (true = có multipart/đính kèm)
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "utf-8");

            // 2.1. Ghi thông tin người gửi
            helper.setFrom(mail.getFrom());
            helper.setReplyTo(mail.getFrom());

            // 2.2. Ghi thông tin người nhận
            helper.setTo(mail.getTo());
            if (!this.isNullOrEmpty(mail.getCc())) {
                helper.setCc(mail.getCc());
            }
            if (!this.isNullOrEmpty(mail.getBcc())) {
                helper.setBcc(mail.getBcc());
            }

            // 2.3. Ghi tiêu đề và nội dung
            helper.setSubject(mail.getSubject());
            helper.setText(mail.getBody(), true); // true = hỗ trợ HTML

            // 2.4. Đính kèm file
            String filenames = mail.getFilenames();
            if (!this.isNullOrEmpty(filenames)) {
                for (String filename : filenames.split("[,;]+")) {
                    File file = new File(filename.trim());
                    if (file.exists()) {
                        helper.addAttachment(file.getName(), file);
                    }
                }
            }

            // 3. Gửi Mail
            mailSender.send(message);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private boolean isNullOrEmpty(String text) {
        return (text == null || text.trim().length() == 0);
    }
}