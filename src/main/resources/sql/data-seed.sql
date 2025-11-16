-- 9개 기업 정보 및 동의 항목 초기 데이터
-- 이 SQL 파일은 DataSeeder가 실행되지 않을 경우를 대비한 대체 초기화 방법입니다.

-- Organizations
INSERT INTO organizations (org_id, name, legal_name, category, description, website, contact_email, contact_phone, isms_certified, certifications, policy_url, logo_url, policy_last_updated, is_active, created_at, updated_at)
VALUES 
('GOOGLE', 'Google', '구글 유한책임회사', 'TECH', '글로벌 IT 기업', 'https://www.google.com', 'privacy@google.com', NULL, true, 'ISMS-P, ISO 27001, ISO 27701, PCI DSS, SOC 2, CSAP', 'https://policies.google.com/privacy?hl=ko', 'https://www.google.com/images/branding/googlelogo/2x/googlelogo_color_272x92dp.png', NOW(), true, NOW(), NOW()),

('NETFLIX', 'Netflix', '넷플릭스서비시스코리아 유한회사', 'ENTERTAINMENT', 'OTT 스트리밍 서비스', 'https://www.netflix.com', 'privacy@netflix.com', NULL, true, 'ISMS-P, PCI DSS, SOC 2', 'https://help.netflix.com/ko/node/100628', 'https://cdn.vox-cdn.com/thumbor/lfpXTYMyJpDlMevYN76o6-2l6A4=/0x0:3151x2048/1400x933/filters:focal(1575x1024:1576x1025)/cdn.vox-cdn.com/uploads/chorus_asset/file/9490719/Netflix_Logo_Print_RGB.jpg', NOW(), true, NOW(), NOW()),

('SHINHAN', '신한은행', '주식회사 신한은행', 'FINANCE', '금융 서비스', 'https://www.shinhan.com', 'privacy@shinhan.com', NULL, false, 'ISO 27001, ISO 27701, PCI DSS', 'https://www.shinhan.com/hpe/index.jsp#050404040000', 'https://www.shinhan.com/resource/images/common/logo.svg', NOW(), true, NOW(), NOW()),

('AGODA', 'Agoda', '아고다페이먼트코리아 유한회사', 'TRAVEL', '여행 예약 플랫폼', 'https://www.agoda.com', 'privacy@agoda.com', NULL, false, 'PCI DSS, SOC 2', 'https://www.agoda.com/ko-kr/info/privacy.html', 'https://cdn6.agoda.net/images/kite-js/logo/agoda/color-default.svg', NOW(), true, NOW(), NOW()),

('INSTAGRAM', 'Instagram', '메타플랫폼스코리아 유한회사', 'SOCIAL', '소셜 미디어 플랫폼', 'https://www.instagram.com', 'privacy@instagram.com', NULL, false, 'ISO 27001, PCI DSS, SOC 2', 'https://privacycenter.instagram.com/policy', 'https://static.cdninstagram.com/rsrc.php/v3/yz/r/ujTY9WayJjn.png', NOW(), true, NOW(), NOW()),

('COUPANG', 'Coupang', '쿠팡 주식회사', 'E_COMMERCE', '이커머스 플랫폼', 'https://www.coupang.com', 'privacy@coupang.com', NULL, true, 'ISMS-P, ISO 27001, PCI DSS', 'https://privacy.coupang.com/ko/center/coupang/', 'https://static.coupangcdn.com/image/upload/v1572563715/common/logo_coupang_w350.png', NOW(), true, NOW(), NOW()),

('UBER', 'Uber', '우버코리아 유한회사', 'TRANSPORT', '승차 공유 서비스', 'https://www.uber.com', 'privacy@uber.com', NULL, false, 'PCI DSS', 'https://www.uber.com/global/ko/privacy-notice-riders-order-recipients/?country=korea&id=k&lang=ko', 'https://d1a3f4spazzrp4.cloudfront.net/arch-frontend/1.1.1/d1a3f4spazzrp4.cloudfront.net/images/uber-logo.svg', NOW(), true, NOW(), NOW()),

('SEVERANCE', '세브란스 병원', '연세대학교 의과대학 강남세브란스병원', 'HEALTHCARE', '의료 서비스', 'https://www.severance.healthcare', 'privacy@severance.healthcare', NULL, true, 'ISMS-P, ISO 27001', 'https://member.severance.healthcare/member/policy/privacy.do', 'https://www.severance.healthcare/_res/sev/img/common/logo.png', NOW(), true, NOW(), NOW()),

('ZOOM', 'ZOOM', '줌비디오커뮤니케이션스코리아 (유)', 'TECH', '화상 회의 플랫폼', 'https://www.zoom.com', 'privacy@zoom.com', NULL, false, 'ISO 27001, SOC 2, CSAP', 'https://www.zoom.com/ko/trust/privacy/', 'https://st1.zoom.us/zoom.ico', NOW(), true, NOW(), NOW())
ON CONFLICT (org_id) DO NOTHING;

-- Consent Purposes (동의 항목 템플릿)
-- Google
INSERT INTO consent_purposes (organization_id, purpose, is_mandatory, sensitivity, description, is_active, created_at, updated_at)
SELECT o.id, 'Google 서비스 약관 동의', true, 'MEDIUM', NULL, true, NOW(), NOW() FROM organizations o WHERE o.org_id = 'GOOGLE'
ON CONFLICT DO NOTHING;

INSERT INTO consent_purposes (organization_id, purpose, is_mandatory, sensitivity, description, is_active, created_at, updated_at)
SELECT o.id, '개인정보 수집 및 이용 동의', true, 'HIGH', NULL, true, NOW(), NOW() FROM organizations o WHERE o.org_id = 'GOOGLE'
ON CONFLICT DO NOTHING;

INSERT INTO consent_purposes (organization_id, purpose, is_mandatory, sensitivity, description, is_active, created_at, updated_at)
SELECT o.id, '위치 정보 이용 약관 동의', true, 'MEDIUM', NULL, true, NOW(), NOW() FROM organizations o WHERE o.org_id = 'GOOGLE'
ON CONFLICT DO NOTHING;

INSERT INTO consent_purposes (organization_id, purpose, is_mandatory, sensitivity, description, is_active, created_at, updated_at)
SELECT o.id, '웹 및 앱 활동 저장', false, 'MEDIUM', NULL, true, NOW(), NOW() FROM organizations o WHERE o.org_id = 'GOOGLE'
ON CONFLICT DO NOTHING;

INSERT INTO consent_purposes (organization_id, purpose, is_mandatory, sensitivity, description, is_active, created_at, updated_at)
SELECT o.id, 'YouTube 기록 저장', false, 'MEDIUM', NULL, true, NOW(), NOW() FROM organizations o WHERE o.org_id = 'GOOGLE'
ON CONFLICT DO NOTHING;

INSERT INTO consent_purposes (organization_id, purpose, is_mandatory, sensitivity, description, is_active, created_at, updated_at)
SELECT o.id, '광고 개인 최적화', false, 'LOW', NULL, true, NOW(), NOW() FROM organizations o WHERE o.org_id = 'GOOGLE'
ON CONFLICT DO NOTHING;

-- Note: 나머지 기업의 동의 항목도 동일한 패턴으로 추가 가능합니다.
-- 실제 운영 시에는 DataSeeder를 통해 자동으로 초기화하는 것을 권장합니다.

