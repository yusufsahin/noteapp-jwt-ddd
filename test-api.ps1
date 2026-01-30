# API Test Script - curl equivalent for PowerShell
$base = "http://127.0.0.1:6700/api"

Write-Host "=== 1. Health Check ===" -ForegroundColor Cyan
try {
    $health = Invoke-RestMethod -Uri "http://127.0.0.1:6700/actuator/health" -TimeoutSec 5
    Write-Host "OK: $($health.status)" -ForegroundColor Green
} catch { Write-Host "SKIP (health may block on DB): $($_.Exception.Message)" -ForegroundColor Yellow }

Write-Host "`n=== 2. Register User ===" -ForegroundColor Cyan
$user = "testuser_" + (Get-Random -Maximum 99999)
$body = @{ username = $user; email = "$user@test.com"; password = "Test123!" } | ConvertTo-Json
try {
    $reg = Invoke-RestMethod -Uri "$base/auth/register" -Method Post -Body $body -ContentType "application/json" -TimeoutSec 10
    $token = $reg.accessToken
    Write-Host "OK: User $user registered, token received" -ForegroundColor Green
} catch { Write-Host "FAIL: $_" -ForegroundColor Red; exit 1 }

Write-Host "`n=== 3. Login ===" -ForegroundColor Cyan
$loginBody = @{ username = $user; password = "Test123!" } | ConvertTo-Json
try {
    $login = Invoke-RestMethod -Uri "$base/auth/login" -Method Post -Body $loginBody -ContentType "application/json" -TimeoutSec 10
    Write-Host "OK: Logged in" -ForegroundColor Green
} catch { Write-Host "FAIL: $_" -ForegroundColor Red }

Write-Host "`n=== 4. Create Note (authenticated) ===" -ForegroundColor Cyan
$noteBody = @{ title = "Test Note"; body = "Hello from curl test" } | ConvertTo-Json
$headers = @{ Authorization = "Bearer $token" }
try {
    $note = Invoke-RestMethod -Uri "$base/notes" -Method Post -Body $noteBody -ContentType "application/json" -Headers $headers -TimeoutSec 10
    Write-Host "OK: Note created, id=$($note.id)" -ForegroundColor Green
    $noteId = $note.id
} catch { Write-Host "FAIL: $_" -ForegroundColor Red }

Write-Host "`n=== 5. List Notes ===" -ForegroundColor Cyan
try {
    $notes = Invoke-RestMethod -Uri "$base/notes" -Method Get -Headers $headers -TimeoutSec 10
    Write-Host "OK: Found $($notes.Count) note(s)" -ForegroundColor Green
} catch { Write-Host "FAIL: $_" -ForegroundColor Red }

Write-Host "`n=== 6. Get Note by ID ===" -ForegroundColor Cyan
try {
    $get = Invoke-RestMethod -Uri "$base/notes/$noteId" -Method Get -Headers $headers -TimeoutSec 10
    Write-Host "OK: Title='$($get.title)' Body='$($get.body)'" -ForegroundColor Green
} catch { Write-Host "FAIL: $_" -ForegroundColor Red }

Write-Host "`n=== 7. Unauthenticated POST (expect 403) ===" -ForegroundColor Cyan
try {
    Invoke-RestMethod -Uri "$base/notes" -Method Post -Body $noteBody -ContentType "application/json" -TimeoutSec 5 -ErrorAction Stop
    Write-Host "UNEXPECTED: Should have returned 403" -ForegroundColor Yellow
} catch {
    if ($_.Exception.Response.StatusCode -eq 403) { Write-Host "OK: 403 Forbidden as expected" -ForegroundColor Green }
    else { Write-Host "Got: $($_.Exception.Response.StatusCode)" -ForegroundColor Yellow }
}

Write-Host "`n=== All tests completed ===" -ForegroundColor Cyan
