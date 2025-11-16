# 메일 API 테스트 가이드

## ✅ 변경 사항
- 모든 메일은 `happytree36lo@naver.com`으로 발송됩니다.
- 실제 기업 이메일 주소와 관계없이 테스트 이메일로 고정 발송됩니다.

## 🔍 메일 API 작동 확인 방법

### 방법 1: 애플리케이션 로그 확인
서버 로그에서 다음 메시지를 확인하세요:

**성공 시:**
```
✅ Email sent successfully to happytree36lo@naver.com for organization [기업명] | Response: {...}
```

**실패 시:**
```
❌ Failed to send consent change email to happytree36lo@naver.com | Error: ...
```

### 방법 2: 실제 이메일 수신 확인
`happytree36lo@naver.com` 메일함을 확인하세요. 동의 상태가 변경될 때마다 알림 메일이 발송됩니다.

### 방법 3: API 호출로 테스트

#### 3-1. 동의 상태 변경 API 호출 (메일 발송 트리거)

**엔드포인트:**
```
PUT /api/v1/orgs/{orgId}/consents/{purpose}/status?status=ACTIVE
```

**예시:**
```bash
# 동의하기 (메일 발송됨)
curl -X PUT "http://localhost:8080/api/v1/orgs/GOOGLE/consents/Google%20서비스%20약관%20동의/status?status=ACTIVE" \
  -H "X-UserId: user1" \
  -H "Content-Type: application/json"

# 철회하기 (메일 발송됨)
curl -X PUT "http://localhost:8080/api/v1/orgs/GOOGLE/consents/Google%20서비스%20약관%20동의/status?status=REVOKED" \
  -H "X-UserId: user1" \
  -H "Content-Type: application/json"
```

**PowerShell 예시:**
```powershell
# 동의하기
Invoke-RestMethod -Uri "http://localhost:8080/api/v1/orgs/GOOGLE/consents/Google%20서비스%20약관%20동의/status?status=ACTIVE" `
  -Method PUT `
  -Headers @{"X-UserId"="user1"; "Content-Type"="application/json"}

# 철회하기
Invoke-RestMethod -Uri "http://localhost:8080/api/v1/orgs/GOOGLE/consents/Google%20서비스%20약관%20동의/status?status=REVOKED" `
  -Method PUT `
  -Headers @{"X-UserId"="user1"; "Content-Type"="application/json"}
```

**주의사항:**
- URL 인코딩 필요: `Google 서비스 약관 동의` → `Google%20서비스%20약관%20동의`
- `X-UserId` 헤더 필수 (2단계 인증 불필요, 헤더만 있으면 됨)

#### 3-2. 사용 가능한 기업 ID와 동의 항목 확인

**기업 목록 조회:**
```bash
curl -X GET "http://localhost:8080/api/v1/orgs" \
  -H "X-UserId: user1"
```

**기업별 동의 항목 조회:**
```bash
curl -X GET "http://localhost:8080/api/v1/orgs/{orgId}/consents" \
  -H "X-UserId: user1"
```

예시 기업 ID:
- `GOOGLE`
- `KAKAO`
- `NAVER`
- `UBER`
- `NETFLIX`
- `AMAZON`
- `MICROSOFT`
- `SAMSUNG`
- `APPLE`

## 📋 테스트 시나리오

### 시나리오 1: Google 동의하기
1. API 호출로 Google 동의 상태를 ACTIVE로 변경
2. 서버 로그에서 메일 발송 시도 로그 확인
3. `happytree36lo@naver.com` 메일함 확인

### 시나리오 2: Google 동의 철회하기
1. API 호출로 Google 동의 상태를 REVOKED로 변경
2. 서버 로그에서 메일 발송 시도 로그 확인
3. `happytree36lo@naver.com` 메일함 확인

## 🔧 문제 해결

### 메일이 발송되지 않는 경우

1. **Flask 메일 서버 확인**
   - Flask 메일 서버가 `http://localhost:5000/api/send-email`에서 실행 중인지 확인
   - 설정 확인: `app.email.service.url` (기본값: `http://localhost:5000/api/send-email`)

2. **로그 확인**
   - 서버 로그에서 에러 메시지 확인
   - `❌ Failed to send...` 메시지가 있으면 에러 내용 확인

3. **네트워크 확인**
   - Spring Boot 서버에서 Flask 메일 서버로의 연결 가능 여부 확인

## 💡 참고사항

- **인증 방식**: `X-UserId` 헤더만 필요 (2단계 인증 불필요)
- **메일 수신 주소**: 항상 `happytree36lo@naver.com`으로 발송
- **메일 발송 실패 시**: 동의 변경은 정상 처리되지만 메일만 발송되지 않음
- **비동기 처리**: 현재는 동기 처리이지만, 향후 비동기 처리로 변경 가능

