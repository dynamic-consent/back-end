package com.example.dynamicconsent.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

/**
 * 메일 발송 서비스
 * Flask 메일 서버 또는 내부 메일 서비스 호출
 */
@Service
public class EmailService {

    private static final Logger logger = LoggerFactory.getLogger(EmailService.class);

    @Value("${app.email.service.url:http://localhost:5000/api/send-email}")
    private String emailServiceUrl;

    private final RestTemplate restTemplate;

    public EmailService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /**
     * 동의 변경 알림 메일 발송
     * @param organizationEmail 기업 이메일 (실제 사용되지 않음, 테스트용으로 happytree36lo@naver.com으로 고정)
     * @param organizationName 기업 이름
     * @param userName 사용자 이름
     * @param consentPurpose 동의 항목
     * @param action 동의/철회
     */
    public void sendConsentChangeNotification(String organizationEmail, String organizationName, 
                                              String userName, String consentPurpose, String action) {
        // 테스트용: 모든 메일을 happytree36lo@naver.com으로 발송
        String testEmail = "happytree36lo@naver.com";
        
        try {
            Map<String, Object> emailRequest = new HashMap<>();
            emailRequest.put("to", testEmail);
            emailRequest.put("subject", String.format("[동의 관리 시스템] 사용자 동의 상태 변경 알림 - %s", action));
            emailRequest.put("body", buildEmailBody(organizationName, userName, consentPurpose, action));

            logger.info("Attempting to send email to: {} | Original org email: {} | Org: {} | User: {} | Action: {}", 
                        testEmail, organizationEmail, organizationName, userName, action);
            
            // Flask 메일 서버 호출
            Map<?, ?> response = restTemplate.postForObject(emailServiceUrl, emailRequest, Map.class);
            
            logger.info("✅ Email sent successfully to {} for organization {} | Response: {}", 
                        testEmail, organizationName, response != null ? response : "null");
        } catch (Exception e) {
            logger.error("❌ Failed to send consent change email to {} | Original org email: {} | Error: {}", 
                         testEmail, organizationEmail, e.getMessage(), e);
            // 메일 발송 실패해도 동의 변경은 정상 처리됨 (비동기 처리 고려)
        }
    }

    private String buildEmailBody(String organizationName, String userName, String consentPurpose, String action) {
        return String.format(
            "안녕하세요 %s 담당자님,\n\n" +
            "동의 관리 시스템에서 사용자의 동의 상태가 변경되었음을 알려드립니다.\n\n" +
            "- 사용자: %s\n" +
            "- 동의 항목: %s\n" +
            "- 변경 상태: %s\n" +
            "- 변경 시각: %s\n\n" +
            "시스템에 로그인하여 동의 상태 변경 내역을 확인해 주시기 바랍니다.\n\n" +
            "감사합니다.\n" +
            "동의 관리 시스템",
            organizationName,
            userName,
            consentPurpose,
            action,
            java.time.LocalDateTime.now().toString()
        );
    }
}

