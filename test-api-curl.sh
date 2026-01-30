#!/bin/bash
# API Test - curl commands (use Git Bash or WSL on Windows)
BASE="http://127.0.0.1:6700/api"

echo "=== 1. Register ==="
REG=$(curl -s -X POST "$BASE/auth/register" \
  -H "Content-Type: application/json" \
  -d '{"username":"curluser","email":"curluser@test.com","password":"Test123!"}')
TOKEN=$(echo $REG | grep -o '"accessToken":"[^"]*' | cut -d'"' -f4)
echo "Token: ${TOKEN:0:30}..."

echo -e "\n=== 2. Login ==="
curl -s -X POST "$BASE/auth/login" \
  -H "Content-Type: application/json" \
  -d '{"username":"curluser","password":"Test123!"}' | head -c 100
echo "..."

echo -e "\n=== 3. Create Note ==="
NOTE=$(curl -s -X POST "$BASE/notes" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"title":"Curl Test Note","body":"Created via curl"}')
NOTE_ID=$(echo $NOTE | grep -o '"id":"[^"]*' | cut -d'"' -f4)
echo "Created note: $NOTE_ID"

echo -e "\n=== 4. List Notes ==="
curl -s -X GET "$BASE/notes" -H "Authorization: Bearer $TOKEN" | head -c 200
echo "..."

echo -e "\n=== 5. Get Note ==="
curl -s -X GET "$BASE/notes/$NOTE_ID" -H "Authorization: Bearer $TOKEN"

echo -e "\n=== 6. Unauthenticated (expect 403) ==="
curl -s -w "\nHTTP %{http_code}" -X POST "$BASE/notes" \
  -H "Content-Type: application/json" \
  -d '{"title":"x","body":"x"}' -o /dev/null
