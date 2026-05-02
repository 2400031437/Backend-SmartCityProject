package com.smartcity.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
@Slf4j
public class EmailService {

    @Autowired(required = false)
    private JavaMailSender mailSender;

    @Value("${app.mail.from:noreply@smartcity.com}")
    private String fromEmail;

    @Value("${app.mail.app-name:Smart City Application}")
    private String appName;

    private boolean isMailConfigured() {
        if (mailSender == null) {
            log.warn("JavaMailSender is not configured. Email skipped.");
            return false;
        }
        return true;
    }

    /**
     * Login notification — async (fire and forget, user doesn't wait)
     */
    @Async
    public void sendLoginNotification(String toEmail, String userName) {
        if (!isMailConfigured()) return;
        try {
            String time = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a"));
            sendHtmlEmail(toEmail,
                    "✅ Login Successful - " + appName,
                    buildLoginEmailHtml(userName, time));
            log.info("✅ Login email sent to {}", toEmail);
        } catch (Exception e) {
            log.error("❌ Login email failed for {}: {}", toEmail, e.getMessage());
        }
    }

    /**
     * Admin custom message — SYNCHRONOUS so errors propagate back to controller
     */
    public void sendAdminMessageToUser(String toEmail, String userName,
                                        String subject, String messageBody) {
        if (!isMailConfigured()) {
            throw new RuntimeException("Email service is not configured on the server.");
        }
        try {
            log.info("📧 Sending admin message to {} | Subject: {}", toEmail, subject);
            sendHtmlEmail(toEmail, subject, buildAdminMessageHtml(userName, subject, messageBody));
            log.info("✅ Admin message sent successfully to {}", toEmail);
        } catch (Exception e) {
            log.error("❌ Admin email failed for {}: {}", toEmail, e.getMessage());
            throw new RuntimeException("Failed to send email: " + e.getMessage());
        }
    }

    private void sendHtmlEmail(String to, String subject, String htmlContent)
            throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
        helper.setFrom(fromEmail);
        helper.setTo(to);
        helper.setSubject(subject);
        helper.setText(htmlContent, true);
        mailSender.send(message);
    }

    private String buildLoginEmailHtml(String userName, String loginTime) {
        return """
            <!DOCTYPE html>
            <html>
            <head><meta charset="UTF-8"></head>
            <body style="margin:0;padding:0;background:#f4f6f9;font-family:'Segoe UI',Arial,sans-serif;">
              <table width="100%%" cellpadding="0" cellspacing="0" style="background:#f4f6f9;padding:40px 0;">
                <tr><td align="center">
                  <table width="580" cellpadding="0" cellspacing="0"
                    style="background:#fff;border-radius:12px;overflow:hidden;box-shadow:0 4px 20px rgba(0,0,0,0.08);">
                    <tr>
                      <td style="background:linear-gradient(135deg,#1d4ed8,#16a34a);padding:32px 40px;text-align:center;">
                        <h1 style="margin:0;color:#fff;font-size:24px;font-weight:700;">🏙️ Smart City Application</h1>
                        <p style="margin:8px 0 0;color:rgba(255,255,255,0.85);font-size:14px;">Secure Login Notification</p>
                      </td>
                    </tr>
                    <tr>
                      <td style="padding:36px 40px;">
                        <h2 style="margin:0 0 12px;color:#111827;font-size:20px;">Hi %s 👋</h2>
                        <p style="color:#6b7280;font-size:15px;line-height:1.6;margin:0 0 20px;">
                          You have successfully logged in to your Smart City account.</p>
                        <div style="background:#f0fdf4;border:1px solid #bbf7d0;border-radius:10px;padding:20px;margin-bottom:20px;">
                          <p style="margin:0 0 10px;font-weight:700;color:#15803d;font-size:15px;">✅ Login Confirmed</p>
                          <p style="margin:4px 0;color:#374151;font-size:14px;"><strong>Time:</strong> %s</p>
                          <p style="margin:4px 0;color:#374151;font-size:14px;"><strong>Status:</strong> Successful</p>
                        </div>
                        <p style="color:#9ca3af;font-size:13px;margin:0;">
                          If this wasn't you, please contact your administrator immediately.</p>
                      </td>
                    </tr>
                    <tr>
                      <td style="background:#f9fafb;padding:18px 40px;text-align:center;border-top:1px solid #e5e7eb;">
                        <p style="margin:0;color:#9ca3af;font-size:12px;">© 2024 Smart City Application. All rights reserved.</p>
                      </td>
                    </tr>
                  </table>
                </td></tr>
              </table>
            </body></html>
            """.formatted(userName, loginTime);
    }

    private String buildAdminMessageHtml(String userName, String subject, String messageBody) {
        return """
            <!DOCTYPE html>
            <html>
            <head><meta charset="UTF-8"></head>
            <body style="margin:0;padding:0;background:#f4f6f9;font-family:'Segoe UI',Arial,sans-serif;">
              <table width="100%%" cellpadding="0" cellspacing="0" style="background:#f4f6f9;padding:40px 0;">
                <tr><td align="center">
                  <table width="580" cellpadding="0" cellspacing="0"
                    style="background:#fff;border-radius:12px;overflow:hidden;box-shadow:0 4px 20px rgba(0,0,0,0.08);">
                    <tr>
                      <td style="background:linear-gradient(135deg,#1d4ed8,#16a34a);padding:32px 40px;text-align:center;">
                        <h1 style="margin:0;color:#fff;font-size:24px;font-weight:700;">🏙️ Smart City Application</h1>
                        <p style="margin:8px 0 0;color:rgba(255,255,255,0.85);font-size:14px;">📩 Message from Administrator</p>
                      </td>
                    </tr>
                    <tr>
                      <td style="padding:36px 40px;">
                        <h2 style="margin:0 0 12px;color:#111827;font-size:20px;">Hi %s 👋</h2>
                        <p style="color:#6b7280;font-size:15px;margin:0 0 20px;">
                          You have received an official message from the Smart City Administrator:</p>

                        <div style="background:#eff6ff;border-left:4px solid #2563eb;border-radius:0 10px 10px 0;padding:22px;margin-bottom:24px;">
                          <p style="margin:0 0 10px;font-weight:700;color:#1d4ed8;font-size:16px;">📌 %s</p>
                          <hr style="border:none;border-top:1px solid #bfdbfe;margin:12px 0;">
                          <p style="margin:0;color:#1e3a5f;font-size:14px;line-height:1.8;white-space:pre-wrap;">%s</p>
                        </div>

                        <p style="color:#9ca3af;font-size:13px;margin:0;">
                          This is an official communication. Please do not reply to this email.</p>
                      </td>
                    </tr>
                    <tr>
                      <td style="background:#f9fafb;padding:18px 40px;text-align:center;border-top:1px solid #e5e7eb;">
                        <p style="margin:0;color:#9ca3af;font-size:12px;">© 2024 Smart City Application. All rights reserved.</p>
                      </td>
                    </tr>
                  </table>
                </td></tr>
              </table>
            </body></html>
            """.formatted(userName, subject, messageBody);
    }
}
