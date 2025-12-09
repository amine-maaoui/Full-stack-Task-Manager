# Testing Guide for Task Management System

## Prerequisites Check

Before testing, ensure:
1. **MongoDB is running** on `localhost:27017`
2. **Java 17+** is installed
3. **Node.js 18+** is installed
4. **Maven** is installed
5. Ports **8080** and **3000** are available

## Quick Start Test

### Step 1: Start MongoDB
```bash
# Windows (if MongoDB is installed as service)
net start MongoDB

# Or start MongoDB manually from installation directory
```

### Step 2: Start Backend
```bash
cd backend
mvn spring-boot:run
```

Wait for: "Started TaskManagementSystemApplication"

### Step 3: Start Frontend (New Terminal)
```bash
cd frontend
npm install  # First time only
npm run dev
```

Wait for: "Local: http://localhost:3000"

### Step 4: Test Backend API
Open browser and navigate to:
- Swagger UI: http://localhost:8080/swagger-ui.html
- API Docs: http://localhost:8080/api-docs

### Step 5: Test Frontend
Open browser and navigate to:
- Application: http://localhost:3000

## Manual Testing Checklist

### 1. Authentication Tests
- [ ] Register a new user (USER role)
- [ ] Register a new admin (ADMIN role)
- [ ] Login with credentials
- [ ] Logout functionality

### 2. Task Management Tests
- [ ] Create a new task
- [ ] Edit an existing task
- [ ] Delete a task
- [ ] Filter tasks by status
- [ ] Filter tasks by priority
- [ ] Filter tasks by category
- [ ] Search tasks
- [ ] Switch between List/Grid/Kanban views
- [ ] Mark task as complete/incomplete

### 3. Category Tests
- [ ] Create a category
- [ ] Edit a category
- [ ] Delete a category
- [ ] Use category in task creation

### 4. Dashboard Tests
- [ ] View task statistics
- [ ] View priority breakdown
- [ ] View status breakdown

### 5. Settings Tests
- [ ] Update profile information
- [ ] Upload/remove profile picture
- [ ] Change notification settings
- [ ] Change display settings
- [ ] Change privacy settings
- [ ] Change productivity settings

### 6. Admin Tests (as ADMIN user)
- [ ] View admin dashboard
- [ ] View all users
- [ ] Delete a user
- [ ] View all tasks in system

## API Endpoint Tests

### Test Register Endpoint
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d "{\"username\":\"testuser\",\"email\":\"test@example.com\",\"password\":\"Test1234\",\"role\":\"USER\"}"
```

### Test Login Endpoint
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d "{\"usernameOrEmail\":\"testuser\",\"password\":\"Test1234\"}"
```

Save the token from response for authenticated requests.

### Test Get Current User (with token)
```bash
curl -X GET http://localhost:8080/api/users/me \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

## Troubleshooting

### Backend won't start
- Check MongoDB connection: `mongodb://localhost:27017/taskit`
- Check if port 8080 is in use: `netstat -ano | findstr :8080`
- Check Java version: `java -version`

### Frontend won't start
- Install dependencies: `cd frontend && npm install`
- Check if port 3000 is in use: `netstat -ano | findstr :3000`
- Check Node version: `node -v`

### API calls failing
- Verify backend is running on port 8080
- Check CORS configuration in backend
- Verify JWT token in request headers

### MongoDB connection errors
- Verify MongoDB is running
- Check connection string in `backend/src/main/resources/application.properties`
- Test MongoDB connection: `mongosh mongodb://localhost:27017`

## Expected Behavior

1. **Login Page**: Dark theme, centered card design
2. **Register Page**: Form with role selection
3. **Dashboard**: Statistics cards showing task counts
4. **Tasks Page**: Multiple view modes, filtering, search
5. **Settings**: Multi-section sidebar with various settings
6. **Admin Pages**: Only accessible to ADMIN role users

