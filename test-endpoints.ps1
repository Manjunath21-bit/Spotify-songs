# Test script for Spring Boot CRUD operations

Write-Host "Testing Spring Boot CRUD Operations..." -ForegroundColor Green

# Wait for application to start
Write-Host "Waiting for application to start..." -ForegroundColor Yellow
Start-Sleep -Seconds 30

# Test Users CRUD
Write-Host "`n=== Testing Users CRUD ===" -ForegroundColor Cyan

# GET all users
Write-Host "Testing GET /api/users" -ForegroundColor White
try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080/api/users" -Method GET
    Write-Host "✅ GET /api/users - Status: $($response.StatusCode)" -ForegroundColor Green
    Write-Host "Response: $($response.Content)" -ForegroundColor Gray
} catch {
    Write-Host "❌ GET /api/users failed: $($_.Exception.Message)" -ForegroundColor Red
}

# POST new user
Write-Host "`nTesting POST /api/users" -ForegroundColor White
$userData = @{
    name = "Test User"
    email = "test@example.com"
    password = "password123"
} | ConvertTo-Json
try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080/api/users" -Method POST -Body $userData -ContentType "application/json"
    Write-Host "✅ POST /api/users - Status: $($response.StatusCode)" -ForegroundColor Green
    Write-Host "Response: $($response.Content)" -ForegroundColor Gray
} catch {
    Write-Host "❌ POST /api/users failed: $($_.Exception.Message)" -ForegroundColor Red
}

# Test Songs CRUD
Write-Host "`n=== Testing Songs CRUD ===" -ForegroundColor Cyan

# GET all songs
Write-Host "Testing GET /api/songs" -ForegroundColor White
try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080/api/songs" -Method GET
    Write-Host "✅ GET /api/songs - Status: $($response.StatusCode)" -ForegroundColor Green
    Write-Host "Response: $($response.Content)" -ForegroundColor Gray
} catch {
    Write-Host "❌ GET /api/songs failed: $($_.Exception.Message)" -ForegroundColor Red
}

# Test Albums CRUD
Write-Host "`n=== Testing Albums CRUD ===" -ForegroundColor Cyan

# GET all albums
Write-Host "Testing GET /api/albums" -ForegroundColor White
try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080/api/albums" -Method GET
    Write-Host "✅ GET /api/albums - Status: $($response.StatusCode)" -ForegroundColor Green
    Write-Host "Response: $($response.Content)" -ForegroundColor Gray
} catch {
    Write-Host "❌ GET /api/albums failed: $($_.Exception.Message)" -ForegroundColor Red
}

# Test Artists CRUD
Write-Host "`n=== Testing Artists CRUD ===" -ForegroundColor Cyan

# GET all artists
Write-Host "Testing GET /api/artists" -ForegroundColor White
try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080/api/artists" -Method GET
    Write-Host "✅ GET /api/artists - Status: $($response.StatusCode)" -ForegroundColor Green
    Write-Host "Response: $($response.Content)" -ForegroundColor Gray
} catch {
    Write-Host "❌ GET /api/artists failed: $($_.Exception.Message)" -ForegroundColor Red
}

# Test Subscriptions CRUD
Write-Host "`n=== Testing Subscriptions CRUD ===" -ForegroundColor Cyan

# GET all subscriptions
Write-Host "Testing GET /api/subscriptions" -ForegroundColor White
try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080/api/subscriptions" -Method GET
    Write-Host "✅ GET /api/subscriptions - Status: $($response.StatusCode)" -ForegroundColor Green
    Write-Host "Response: $($response.Content)" -ForegroundColor Gray
} catch {
    Write-Host "❌ GET /api/subscriptions failed: $($_.Exception.Message)" -ForegroundColor Red
}

# Test Swagger UI
Write-Host "`n=== Testing Swagger UI ===" -ForegroundColor Cyan

Write-Host "Testing GET /swagger-ui.html" -ForegroundColor White
try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080/swagger-ui.html" -Method GET
    Write-Host "✅ Swagger UI accessible - Status: $($response.StatusCode)" -ForegroundColor Green
} catch {
    Write-Host "❌ Swagger UI failed: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n=== Test Complete ===" -ForegroundColor Green
