# PowerShell Script to Test Task Management System API

Write-Host "Testing Task Management System API..." -ForegroundColor Green
Write-Host ""

# Check if backend is running
Write-Host "1. Checking if backend is running on port 8080..." -ForegroundColor Yellow
try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080/api-docs" -TimeoutSec 5 -UseBasicParsing
    Write-Host "   ✓ Backend is running! (Status: $($response.StatusCode))" -ForegroundColor Green
} catch {
    Write-Host "   ✗ Backend is not running. Please start it first." -ForegroundColor Red
    Write-Host "   Error: $($_.Exception.Message)" -ForegroundColor Red
    exit 1
}

# Test Register Endpoint
Write-Host ""
Write-Host "2. Testing Register Endpoint..." -ForegroundColor Yellow
$registerData = @{
    username = "testuser$(Get-Random -Maximum 10000)"
    email = "test$(Get-Random -Maximum 10000)@example.com"
    password = "Test1234"
    role = "USER"
} | ConvertTo-Json

try {
    $response = Invoke-RestMethod -Uri "http://localhost:8080/api/auth/register" `
        -Method POST `
        -ContentType "application/json" `
        -Body $registerData
    Write-Host "   ✓ User registered successfully!" -ForegroundColor Green
    Write-Host "   User ID: $($response.data.id)" -ForegroundColor Cyan
} catch {
    Write-Host "   ✗ Registration failed" -ForegroundColor Red
    Write-Host "   Error: $($_.Exception.Message)" -ForegroundColor Red
}

# Test Login Endpoint
Write-Host ""
Write-Host "3. Testing Login Endpoint..." -ForegroundColor Yellow
$loginData = @{
    usernameOrEmail = ($registerData | ConvertFrom-Json).username
    password = "Test1234"
} | ConvertTo-Json

try {
    $response = Invoke-RestMethod -Uri "http://localhost:8080/api/auth/login" `
        -Method POST `
        -ContentType "application/json" `
        -Body $loginData
    $token = $response.token
    Write-Host "   ✓ Login successful!" -ForegroundColor Green
    Write-Host "   Token received: $($token.Substring(0, 20))..." -ForegroundColor Cyan
    
    # Test Get Current User
    Write-Host ""
    Write-Host "4. Testing Get Current User (Authenticated)..." -ForegroundColor Yellow
    $headers = @{
        "Authorization" = "Bearer $token"
    }
    
    try {
        $userResponse = Invoke-RestMethod -Uri "http://localhost:8080/api/users/me" `
            -Method GET `
            -Headers $headers
        Write-Host "   ✓ Authenticated request successful!" -ForegroundColor Green
        Write-Host "   Username: $($userResponse.username)" -ForegroundColor Cyan
        Write-Host "   Email: $($userResponse.email)" -ForegroundColor Cyan
    } catch {
        Write-Host "   ✗ Authenticated request failed" -ForegroundColor Red
        Write-Host "   Error: $($_.Exception.Message)" -ForegroundColor Red
    }
    
} catch {
    Write-Host "   ✗ Login failed" -ForegroundColor Red
    Write-Host "   Error: $($_.Exception.Message)" -ForegroundColor Red
}

# Test Swagger UI
Write-Host ""
Write-Host "5. Testing Swagger UI..." -ForegroundColor Yellow
try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080/swagger-ui.html" -TimeoutSec 5 -UseBasicParsing
    Write-Host "   ✓ Swagger UI is accessible!" -ForegroundColor Green
    Write-Host "   Visit: http://localhost:8080/swagger-ui.html" -ForegroundColor Cyan
} catch {
    Write-Host "   ✗ Swagger UI not accessible" -ForegroundColor Red
}

Write-Host ""
Write-Host "API Testing Complete!" -ForegroundColor Green

