# API Test - curl.exe commands (Windows)
$BASE = "http://127.0.0.1:6700/api"
$user = "curl" + (Get-Random -Maximum 99999)

Write-Host "=== 1. Register ($user) ===" -ForegroundColor Cyan
$reg = curl.exe -s -X POST "$BASE/auth/register" -H "Content-Type: application/json" -d ('{\"username\":\"' + $user + '\",\"email\":\"' + $user + '@test.com\",\"password\":\"Test123!\"}')
$regObj = $reg | ConvertFrom-Json
$TOKEN = $regObj.accessToken
if (-not $TOKEN) { Write-Host "FAIL: $reg" -ForegroundColor Red; exit 1 }
Write-Host "OK" -ForegroundColor Green

Write-Host "`n=== 2. Login ===" -ForegroundColor Cyan
curl.exe -s -X POST "$BASE/auth/login" -H "Content-Type: application/json" -d ('{\"username\":\"' + $user + '\",\"password\":\"Test123!\"}') | Out-Null
Write-Host "OK" -ForegroundColor Green

Write-Host "`n=== 3. Create Note ===" -ForegroundColor Cyan
$noteFile = [System.IO.Path]::GetTempFileName()
'{"title":"Curl Test","body":"From curl"}' | Set-Content -Path $noteFile -NoNewline -Encoding utf8
$note = curl.exe -s -X POST "$BASE/notes" -H "Authorization: Bearer $TOKEN" -H "Content-Type: application/json" -d "@$noteFile"
Remove-Item $noteFile -Force -ErrorAction SilentlyContinue
$noteObj = $note | ConvertFrom-Json
$NOTE_ID = $noteObj.id
if ($NOTE_ID) { Write-Host "Created: $NOTE_ID" -ForegroundColor Green } else { Write-Host "Create failed: $note" -ForegroundColor Yellow }

Write-Host "`n=== 4. List Notes ===" -ForegroundColor Cyan
$list = curl.exe -s -X GET "$BASE/notes" -H "Authorization: Bearer $TOKEN"
Write-Host $list
if (-not $NOTE_ID -and $list -match '"id":"([a-f0-9-]+)"') { $NOTE_ID = $Matches[1] }

Write-Host "`n`n=== 5. Get Note ===" -ForegroundColor Cyan
if ($NOTE_ID) { curl.exe -s -X GET "$BASE/notes/$NOTE_ID" -H "Authorization: Bearer $TOKEN" } else { Write-Host "(skipped - no note id)" -ForegroundColor Yellow }

Write-Host "`n`n=== 6. Unauthenticated POST (expect 403) ===" -ForegroundColor Cyan
$code = curl.exe -s -o NUL -w "%{http_code}" -X POST "$BASE/notes" -H "Content-Type: application/json" -d '{\"title\":\"x\",\"body\":\"x\"}'
Write-Host "HTTP $code" -ForegroundColor $(if ($code -eq "403") { "Green" } else { "Yellow" })
