package com.example.dynamicconsent.config;

import com.example.dynamicconsent.domain.model.*;
import com.example.dynamicconsent.domain.model.enums.*;
import com.example.dynamicconsent.domain.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Set;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OrganizationRepository organizationRepository;

    @Autowired
    private ConsentRepository consentRepository;

    @Autowired
    private ConsentEventRepository eventRepository;

    @Autowired
    private NoticeRepository noticeRepository;

    @Autowired
    private com.example.dynamicconsent.domain.repository.ConsentPurposeRepository consentPurposeRepository;

    @Override
    public void run(String... args) throws Exception {
        // Skip if organizations already exist
        if (organizationRepository.count() > 0) {
            return;
        }

        // Create users
        User user1 = new User();
        user1.setUserId("user1");
        user1.setDisplayName("John Doe");
        user1.setEmail("john@example.com");
        userRepository.save(user1);

        User user2 = new User();
        user2.setUserId("user2");
        user2.setDisplayName("Jane Smith");
        user2.setEmail("jane@example.com");
        userRepository.save(user2);

        // Create 9 companies with consent items
        seedCompaniesAndConsentItems();

        // Create organizations
        Organization bank1 = new Organization();
        bank1.setOrgId("BANK001");
        bank1.setName("First Bank");
        bank1.setCategory("FINANCE");
        bank1.setDescription("Personal banking services");
        bank1.setIsmsCertified(true);
        organizationRepository.save(bank1);

        Organization bank2 = new Organization();
        bank2.setOrgId("BANK002");
        bank2.setName("Second Bank");
        bank2.setCategory("FINANCE");
        bank2.setDescription("Personal banking services");
        bank2.setIsmsCertified(false);
        organizationRepository.save(bank2);

        Organization hospital = new Organization();
        hospital.setOrgId("HOSPITAL001");
        hospital.setName("City Hospital");
        hospital.setCategory("HEALTHCARE");
        hospital.setDescription("Medical services");
        hospital.setIsmsCertified(true);
        organizationRepository.save(hospital);

        Organization insurance = new Organization();
        insurance.setOrgId("INSURANCE001");
        insurance.setName("Life Insurance");
        insurance.setCategory("INSURANCE");
        insurance.setDescription("Life insurance services");
        insurance.setIsmsCertified(true);
        organizationRepository.save(insurance);

        Organization gov = new Organization();
        gov.setOrgId("GOV001");
        gov.setName("Government Office");
        gov.setCategory("GOVERNMENT");
        gov.setDescription("Government services");
        gov.setIsmsCertified(true);
        organizationRepository.save(gov);

        // Create consents
        Consent consent1 = new Consent();
        consent1.setUser(user1);
        consent1.setOrganization(bank1);
        consent1.setStatus(ConsentStatus.ACTIVE);
        consent1.setSensitivity(DataSensitivity.HIGH);
        consent1.setScopes(Set.of(ConsentScope.PERSONAL_INFO, ConsentScope.FINANCIAL_INFO));
        consent1.setValidFrom(Instant.now().minusSeconds(86400 * 30)); // 30 days ago
        consent1.setValidUntil(Instant.now().plusSeconds(86400 * 365)); // 1 year from now
        consent1.setPurpose("Account opening and financial services");
        consent1.setSharedOrganizationCount(2);
        consentRepository.save(consent1);

        Consent consent2 = new Consent();
        consent2.setUser(user1);
        consent2.setOrganization(hospital);
        consent2.setStatus(ConsentStatus.ACTIVE);
        consent2.setSensitivity(DataSensitivity.HIGH);
        consent2.setScopes(Set.of(ConsentScope.PERSONAL_INFO, ConsentScope.HEALTH_INFO));
        consent2.setValidFrom(Instant.now().minusSeconds(86400 * 15)); // 15 days ago
        consent2.setValidUntil(Instant.now().plusSeconds(86400 * 180)); // 6 months from now
        consent2.setPurpose("Medical treatment and health services");
        consent2.setSharedOrganizationCount(1);
        consentRepository.save(consent2);

        Consent consent3 = new Consent();
        consent3.setUser(user2);
        consent3.setOrganization(insurance);
        consent3.setStatus(ConsentStatus.ACTIVE);
        consent3.setSensitivity(DataSensitivity.MEDIUM);
        consent3.setScopes(Set.of(ConsentScope.PERSONAL_INFO));
        consent3.setValidFrom(Instant.now().minusSeconds(86400 * 7)); // 7 days ago
        consent3.setValidUntil(Instant.now().plusSeconds(86400 * 365)); // 1 year from now
        consent3.setPurpose("Insurance policy management");
        consent3.setSharedOrganizationCount(0);
        consentRepository.save(consent3);

        Consent consent4 = new Consent();
        consent4.setUser(user2);
        consent4.setOrganization(gov);
        consent4.setStatus(ConsentStatus.REVOKED);
        consent4.setSensitivity(DataSensitivity.LOW);
        consent4.setScopes(Set.of(ConsentScope.PERSONAL_INFO));
        consent4.setValidFrom(Instant.now().minusSeconds(86400 * 60)); // 60 days ago
        consent4.setValidUntil(Instant.now().minusSeconds(86400 * 30)); // 30 days ago
        consent4.setPurpose("Basic government services");
        consent4.setRevokeReason("No longer needed");
        consentRepository.save(consent4);

        // Create consent events
        createConsentEvent(consent1, ConsentEventType.CREATED, "Consent created", eventRepository);
        createConsentEvent(consent1, ConsentEventType.SHARED, "Data shared with partner organization", eventRepository);
        createConsentEvent(consent2, ConsentEventType.CREATED, "Consent created", eventRepository);
        createConsentEvent(consent2, ConsentEventType.SHARED, "Data shared with insurance company", eventRepository);
        createConsentEvent(consent3, ConsentEventType.CREATED, "Consent created", eventRepository);
        createConsentEvent(consent4, ConsentEventType.CREATED, "Consent created", eventRepository);
        createConsentEvent(consent4, ConsentEventType.REVOKED, "Consent revoked", eventRepository);

        // Create notices
        Notice notice1 = new Notice();
        notice1.setTitle("System Maintenance Notice");
        notice1.setContent("System will be under maintenance on Sunday from 2AM to 4AM.");
        notice1.setCategory(NoticeCategory.GENERAL);
        notice1.setPriority(1);
        noticeRepository.save(notice1);

        Notice notice2 = new Notice();
        notice2.setTitle("New Feature Release");
        notice2.setContent("We have released new features for better user experience.");
        notice2.setCategory(NoticeCategory.UPDATE);
        notice2.setPriority(2);
        noticeRepository.save(notice2);

        Notice notice3 = new Notice();
        notice3.setTitle("Security Alert");
        notice3.setContent("Please update your password for security reasons.");
        notice3.setCategory(NoticeCategory.URGENT);
        notice3.setPriority(3);
        noticeRepository.save(notice3);
    }

    private void seedCompaniesAndConsentItems() {

        // 1. Google
        Organization google = createOrganization("GOOGLE", "Google", "TECH",
                "구글 유한책임회사", "https://www.google.com",
                "ISMS-P, ISO 27001, ISO 27701, PCI DSS, SOC 2, CSAP",
                "https://policies.google.com/privacy?hl=ko",
                "https://www.google.com/images/branding/googlelogo/2x/googlelogo_color_272x92dp.png");
        
        // Google 필수 동의 항목
        createConsentItem(google, "Google 서비스 약관 동의", true, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.PERSONAL_INFO));
        createConsentItem(google, "개인정보 수집 및 이용 동의", true, DataSensitivity.HIGH, 
                Set.of(ConsentScope.PERSONAL_INFO));
        createConsentItem(google, "위치 정보 이용 약관 동의", true, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.LOCATION));
        
        // Google 선택 동의 항목
        createConsentItem(google, "웹 및 앱 활동 저장", false, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.PERSONAL_INFO));
        createConsentItem(google, "YouTube 기록 저장", false, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.PERSONAL_INFO));
        createConsentItem(google, "광고 개인 최적화", false, DataSensitivity.LOW, 
                Set.of(ConsentScope.PERSONAL_INFO));

        // 2. Netflix
        Organization netflix = createOrganization("NETFLIX", "Netflix", "ENTERTAINMENT",
                "넷플릭스서비시스코리아 유한회사", "https://www.netflix.com",
                "ISMS-P, PCI DSS, SOC 2",
                "https://help.netflix.com/ko/node/100628",
                "https://cdn.vox-cdn.com/thumbor/lfpXTYMyJpDlMevYN76o6-2l6A4=/0x0:3151x2048/1400x933/filters:focal(1575x1024:1576x1025)/cdn.vox-cdn.com/uploads/chorus_asset/file/9490719/Netflix_Logo_Print_RGB.jpg");
        
        createConsentItem(netflix, "이용 약관 동의", true, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.PERSONAL_INFO));
        createConsentItem(netflix, "개인정보 수집 및 이용 동의", true, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.PERSONAL_INFO));
        createConsentItem(netflix, "국외 이전 동의", true, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.PERSONAL_INFO));
        
        createConsentItem(netflix, "마케팅 정보 수신 동의", false, DataSensitivity.LOW, 
                Set.of(ConsentScope.PERSONAL_INFO));
        createConsentItem(netflix, "콘텐츠 취향 맞춤 정보 제공", false, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.PERSONAL_INFO));
        createConsentItem(netflix, "테스트 참여 동의", false, DataSensitivity.LOW, 
                Set.of(ConsentScope.PERSONAL_INFO));

        // 3. 신한은행
        Organization shinhan = createOrganization("SHINHAN", "신한은행", "FINANCE",
                "주식회사 신한은행", "https://www.shinhan.com",
                "ISO 27001, ISO 27701, PCI DSS",
                "https://www.shinhan.com/hpe/index.jsp#050404040000",
                "https://www.shinhan.com/resource/images/common/logo.svg");
        
        createConsentItem(shinhan, "개인(신용)정보 수집·이용 동의", true, DataSensitivity.HIGH, 
                Set.of(ConsentScope.PERSONAL_INFO, ConsentScope.FINANCIAL_INFO));
        createConsentItem(shinhan, "고유식별정보 처리 동의", true, DataSensitivity.HIGH, 
                Set.of(ConsentScope.IDENTIFICATION));
        createConsentItem(shinhan, "통신사/나이스평가정보 등을 통한 본인 인증 동의", true, DataSensitivity.HIGH, 
                Set.of(ConsentScope.IDENTIFICATION));
        
        createConsentItem(shinhan, "개인(신용)정보 수집·이용 동의(상품서비스 안내 등)", false, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.PERSONAL_INFO, ConsentScope.FINANCIAL_INFO));
        createConsentItem(shinhan, "개인(신용)정보 제3자 제공 동의", false, DataSensitivity.HIGH, 
                Set.of(ConsentScope.PERSONAL_INFO, ConsentScope.FINANCIAL_INFO));
        createConsentItem(shinhan, "바이오정보(지문/Face ID) 등록 및 이용 동의", false, DataSensitivity.HIGH, 
                Set.of(ConsentScope.IDENTIFICATION));

        // 4. Agoda
        Organization agoda = createOrganization("AGODA", "Agoda", "TRAVEL",
                "아고다페이먼트코리아 유한회사", "https://www.agoda.com",
                "PCI DSS, SOC 2",
                "https://www.agoda.com/ko-kr/info/privacy.html",
                "https://cdn6.agoda.net/images/kite-js/logo/agoda/color-default.svg");
        
        createConsentItem(agoda, "이용 약관 및 개인정보 처리방침 동의", true, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.PERSONAL_INFO));
        createConsentItem(agoda, "개인정보 제3자 제공 동의", true, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.PERSONAL_INFO));
        createConsentItem(agoda, "결제 정보 수집 및 처리 동의", true, DataSensitivity.HIGH, 
                Set.of(ConsentScope.FINANCIAL_INFO));
        
        createConsentItem(agoda, "아고다 특가 및 프로모션 수신 동의", false, DataSensitivity.LOW, 
                Set.of(ConsentScope.PERSONAL_INFO));
        createConsentItem(agoda, "쿠키 수집 및 타겟팅 광고 동의", false, DataSensitivity.LOW, 
                Set.of(ConsentScope.PERSONAL_INFO));
        createConsentItem(agoda, "제3자 마케팅 파트너 앞 정보 제공", false, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.PERSONAL_INFO));

        // 5. Instagram
        Organization instagram = createOrganization("INSTAGRAM", "Instagram", "SOCIAL",
                "메타플랫폼스코리아 유한회사", "https://www.instagram.com",
                "ISO 27001, PCI DSS, SOC 2",
                "https://privacycenter.instagram.com/policy",
                "https://static.cdninstagram.com/rsrc.php/v3/yz/r/ujTY9WayJjn.png");
        
        createConsentItem(instagram, "이용 약관 동의", true, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.PERSONAL_INFO));
        createConsentItem(instagram, "데이터 정책 동의", true, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.PERSONAL_INFO));
        createConsentItem(instagram, "기기 정보 접근 권한", true, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.PERSONAL_INFO));
        
        createConsentItem(instagram, "연락처 동기화", false, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.CONTACT));
        createConsentItem(instagram, "정밀 위치 정보 공유", false, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.LOCATION));
        createConsentItem(instagram, "타 앱/웹사이트 활동 기반 광고 허용", false, DataSensitivity.LOW, 
                Set.of(ConsentScope.PERSONAL_INFO));

        // 6. Coupang
        Organization coupang = createOrganization("COUPANG", "Coupang", "E_COMMERCE",
                "쿠팡 주식회사", "https://www.coupang.com",
                "ISMS-P, ISO 27001, PCI DSS",
                "https://privacy.coupang.com/ko/center/coupang/",
                "https://static.coupangcdn.com/image/upload/v1572563715/common/logo_coupang_w350.png");
        
        createConsentItem(coupang, "전자금융거래 이용 약관", true, DataSensitivity.HIGH, 
                Set.of(ConsentScope.FINANCIAL_INFO));
        createConsentItem(coupang, "개인정보 수집 및 이용 동의", true, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.PERSONAL_INFO));
        createConsentItem(coupang, "개인정보 제3자 제공 동의 (판매자)", true, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.PERSONAL_INFO));
        
        createConsentItem(coupang, "마케팅 정보 수신 동의", false, DataSensitivity.LOW, 
                Set.of(ConsentScope.PERSONAL_INFO));
        createConsentItem(coupang, "개인정보의 국외 이전", false, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.PERSONAL_INFO));
        createConsentItem(coupang, "위치기반 서비스 이용 약관", false, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.LOCATION));

        // 7. Uber
        Organization uber = createOrganization("UBER", "Uber", "TRANSPORT",
                "우버코리아 유한회사", "https://www.uber.com",
                "PCI DSS",
                "https://www.uber.com/global/ko/privacy-notice-riders-order-recipients/?country=korea&id=k&lang=ko",
                "https://d1a3f4spazzrp4.cloudfront.net/arch-frontend/1.1.1/d1a3f4spazzrp4.cloudfront.net/images/uber-logo.svg");
        
        createConsentItem(uber, "서비스 이용 약관 및 개인정보 처리방침", true, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.PERSONAL_INFO));
        createConsentItem(uber, "위치 정보 수집 및 이용 동의", true, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.LOCATION));
        createConsentItem(uber, "전자금융거래 약관 동의", true, DataSensitivity.HIGH, 
                Set.of(ConsentScope.FINANCIAL_INFO));
        
        createConsentItem(uber, "위치 정보 '항상' 허용", false, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.LOCATION));
        createConsentItem(uber, "마케팅 알림(Push/Email) 수신 동의", false, DataSensitivity.LOW, 
                Set.of(ConsentScope.PERSONAL_INFO));
        createConsentItem(uber, "주소록 연동 및 친구 초대", false, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.CONTACT));

        // 8. 세브란스 병원
        Organization severance = createOrganization("SEVERANCE", "세브란스 병원", "HEALTHCARE",
                "연세대학교 의과대학 강남세브란스병원", "https://www.severance.healthcare",
                "ISMS-P, ISO 27001",
                "https://member.severance.healthcare/member/policy/privacy.do",
                "https://www.severance.healthcare/_res/sev/img/common/logo.png");
        
        createConsentItem(severance, "진료/검사/입원 서비스를 위한 개인정보 수집·이용", true, DataSensitivity.HIGH, 
                Set.of(ConsentScope.PERSONAL_INFO, ConsentScope.HEALTH_INFO));
        createConsentItem(severance, "고유식별정보 처리 동의", true, DataSensitivity.HIGH, 
                Set.of(ConsentScope.IDENTIFICATION));
        createConsentItem(severance, "민감정보(건강정보) 처리 동의", true, DataSensitivity.HIGH, 
                Set.of(ConsentScope.HEALTH_INFO));
        
        createConsentItem(severance, "진료 정보 외 추가 서비스 안내", false, DataSensitivity.LOW, 
                Set.of(ConsentScope.PERSONAL_INFO));
        createConsentItem(severance, "지정 보호자에게 진료 정보(수술 경과 등) SMS 발송", false, DataSensitivity.HIGH, 
                Set.of(ConsentScope.HEALTH_INFO));
        createConsentItem(severance, "연구/통계 목적의 의학 연구 활용 동의", false, DataSensitivity.HIGH, 
                Set.of(ConsentScope.HEALTH_INFO));

        // 9. ZOOM
        Organization zoom = createOrganization("ZOOM", "ZOOM", "TECH",
                "줌비디오커뮤니케이션스코리아 (유)", "https://www.zoom.com",
                "ISO 27001, SOC 2, CSAP",
                "https://www.zoom.com/ko/trust/privacy/",
                "https://st1.zoom.us/zoom.ico");
        
        createConsentItem(zoom, "서비스 약관 및 개인정보 처리방침", true, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.PERSONAL_INFO));
        createConsentItem(zoom, "진단 데이터 및 서비스 로그 수집", true, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.PERSONAL_INFO));
        createConsentItem(zoom, "오디오/비디오 데이터 처리 동의", true, DataSensitivity.HIGH, 
                Set.of(ConsentScope.PERSONAL_INFO));
        
        createConsentItem(zoom, "마케팅 커뮤니케이션 수신", false, DataSensitivity.LOW, 
                Set.of(ConsentScope.PERSONAL_INFO));
        createConsentItem(zoom, "클라우드 녹화 저장", false, DataSensitivity.HIGH, 
                Set.of(ConsentScope.PERSONAL_INFO));
        createConsentItem(zoom, "캘린더 통합", false, DataSensitivity.MEDIUM, 
                Set.of(ConsentScope.PERSONAL_INFO));
    }

    private Organization createOrganization(String orgId, String name, String category,
                                            String legalName, String website, String certifications,
                                            String policyUrl, String logoUrl) {
        Organization org = new Organization();
        org.setOrgId(orgId);
        org.setName(name);
        org.setCategory(category);
        org.setLegalName(legalName);
        org.setWebsite(website);
        org.setCertifications(certifications);
        org.setPolicyUrl(policyUrl);
        org.setLogoUrl(logoUrl);
        org.setIsmsCertified(certifications != null && certifications.contains("ISMS-P"));
        org.setPolicyLastUpdated(Instant.now());
        org.setIsActive(true);
        return organizationRepository.save(org);
    }

    private void createConsentItem(Organization org, String purpose, boolean isMandatory,
                                   DataSensitivity sensitivity, Set<ConsentScope> scopes) {
        com.example.dynamicconsent.domain.model.ConsentPurpose consentPurpose = new com.example.dynamicconsent.domain.model.ConsentPurpose();
        consentPurpose.setOrganization(org);
        consentPurpose.setPurpose(purpose);
        consentPurpose.setIsMandatory(isMandatory);
        consentPurpose.setSensitivity(sensitivity);
        consentPurpose.setScopes(scopes);
        consentPurpose.setIsActive(true);
        consentPurposeRepository.save(consentPurpose);
    }

    private void createConsentEvent(Consent consent, ConsentEventType type, String details, ConsentEventRepository eventRepo) {
        ConsentEvent event = new ConsentEvent();
        event.setConsent(consent);
        event.setUser(consent.getUser());
        event.setType(type);
        event.setDetails(details);
        event.setOrganizationName(consent.getOrganization().getName());
        eventRepo.save(event);
    }
}