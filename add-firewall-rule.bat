@echo off
echo 방화벽 규칙 추가 중...
netsh advfirewall firewall add rule name="Allow Backend Port 8080" dir=in action=allow protocol=TCP localport=8080
if %errorlevel% == 0 (
    echo 방화벽 규칙이 성공적으로 추가되었습니다.
) else (
    echo 방화벽 규칙 추가 실패. 관리자 권한이 필요할 수 있습니다.
)
pause


