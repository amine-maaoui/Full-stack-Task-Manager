# Task Management System

A complete, full-stack Task Management System built with Spring Boot (backend) and React (frontend), featuring a modern dark UI design. This is an academic project demonstrating best practices in web development.

## 🚀 Features

### Backend (Spring Boot)
- RESTful API with comprehensive endpoints
- JWT-based authentication and authorization
- MongoDB database integration
- Role-based access control (USER, ADMIN)
- Spring Security configuration
- Input validation and error handling
- Swagger/OpenAPI documentation
- File upload support

### Frontend (React)
- Modern dark theme UI
- Responsive design (mobile-friendly)
- Task management with multiple views (List, Grid, Kanban)
- Real-time task filtering and sorting
- User profile management
- Comprehensive settings pages
- Admin dashboard and user management
- Toast notifications
- Protected routes

## 📋 Tech Stack

### Backend
- Java 17+
- Spring Boot 3.2.0
- Spring Data MongoDB
- Spring Security
- JWT (jjwt)
- Lombok
- Maven
- Springdoc OpenAPI (Swagger)

### Frontend
- React 18+
- Vite
- React Router v6
- Tailwind CSS
- Axios
- React Hook Form
- Yup (validation)
- React Hot Toast
- Lucide React (icons)
- Date-fns

### Database
- MongoDB (local or Atlas)

## 🛠️ Installation & Setup

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- Node.js 18+
- MongoDB (local installation or MongoDB Atlas account)

### Backend Setup

1. **Navigate to backend directory**
   ```bash
   cd backend
   ```

2. **Configure MongoDB**
   - Update `src/main/resources/application.properties` with your MongoDB connection string:
   ```properties
   spring.data.mongodb.uri=mongodb://localhost:27017/taskit
   ```

3. **Build and run**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

   The backend will start on `http://localhost:8081`

4. **Access Swagger UI**
   - Open `http://localhost:8081/swagger-ui.html` for API documentation

### Frontend Setup

1. **Navigate to frontend directory**
   ```bash
   cd frontend
   ```

2. **Install dependencies**
   ```bash
   npm install
   ```

3. **Start development server**
   ```bash
   npm run dev
   ```

   The frontend will start on `http://localhost:3000`

## 📁 Project Structure

```
TASKIT/
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/taskit/
│   │   │   │   ├── config/          # Configuration classes
│   │   │   │   ├── controller/      # REST controllers
│   │   │   │   ├── dto/             # Data Transfer Objects
│   │   │   │   ├── entity/          # MongoDB entities
│   │   │   │   ├── repository/      # MongoDB repositories
│   │   │   │   ├── security/        # Security configuration
│   │   │   │   ├── service/         # Business logic
│   │   │   │   ├── util/            # Utility classes
│   │   │   │   └── exception/       # Exception handlers
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/
│   └── pom.xml
├── frontend/
│   ├── src/
│   │   ├── components/      # Reusable components
│   │   ├── contexts/        # React contexts
│   │   ├── pages/           # Page components
│   │   ├── services/        # API services
│   │   ├── App.jsx
│   │   └── main.jsx
│   ├── public/
│   └── package.json
└── README.md
```

## 🔐 Default Configuration

- **Backend Port**: 8081
- **Frontend Port**: 3000
- **JWT Expiration**: 24 hours
- **Max File Upload**: 5MB
- **CORS**: Enabled for localhost:3000 and localhost:5173

## 📚 API Endpoints

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login (returns JWT token)
- `POST /api/auth/logout` - Logout
- `GET /api/auth/verify-email/{token}` - Verify email

### Users
- `GET /api/users/me` - Get current user profile
- `PUT /api/users/me` - Update current user profile
- `PUT /api/users/me/password` - Change password
- `POST /api/users/me/avatar` - Upload profile picture
- `DELETE /api/users/me/avatar` - Remove profile picture
- `DELETE /api/users/me` - Delete account

### Tasks
- `GET /api/tasks` - Get all tasks (with filters)
- `GET /api/tasks/{id}` - Get task by ID
- `POST /api/tasks` - Create new task
- `PUT /api/tasks/{id}` - Update task
- `PATCH /api/tasks/{id}/status` - Update task status
- `PATCH /api/tasks/{id}/complete` - Mark task as completed
- `DELETE /api/tasks/{id}` - Delete task
- `GET /api/tasks/statistics` - Get task statistics

### Categories
- `GET /api/categories` - Get all categories
- `POST /api/categories` - Create new category
- `PUT /api/categories/{id}` - Update category
- `DELETE /api/categories/{id}` - Delete category

### Notifications
- `GET /api/notifications` - Get all notifications
- `PATCH /api/notifications/{id}/read` - Mark as read
- `PATCH /api/notifications/read-all` - Mark all as read
- `DELETE /api/notifications/{id}` - Delete notification

### Settings
- `GET /api/settings` - Get user settings
- `PUT /api/settings` - Update settings
- `PUT /api/settings/notifications` - Update notification preferences
- `PUT /api/settings/display` - Update display preferences
- `PUT /api/settings/privacy` - Update privacy preferences
- `PUT /api/settings/productivity` - Update productivity preferences

### Admin (ADMIN role only)
- `GET /api/admin/dashboard` - Get admin dashboard statistics
- `GET /api/admin/users` - Get all users
- `GET /api/admin/users/{id}` - Get user by ID
- `PUT /api/admin/users/{id}` - Update user
- `DELETE /api/admin/users/{id}` - Delete user
- `GET /api/admin/tasks` - Get all tasks
- `DELETE /api/admin/tasks/{id}` - Delete any task

For complete API documentation, visit `http://localhost:8081/swagger-ui.html` when the backend is running.

## 🎨 UI Features

- **Dark Theme**: Modern dark UI with custom color palette
- **Responsive Design**: Works on desktop, tablet, and mobile
- **Task Views**: Switch between List, Grid, and Kanban views
- **Real-time Updates**: Instant feedback with toast notifications
- **Loading States**: Skeleton loaders and loading indicators
- **Form Validation**: Client-side and server-side validation
- **Error Handling**: User-friendly error messages

## 🔒 Security Features

- JWT-based authentication
- Password encryption with BCrypt
- Role-based access control
- Protected API endpoints
- CORS configuration
- Input validation
- Secure password requirements

## 📝 Notes

- All passwords must be at least 8 characters with one uppercase letter and one number
- JWT tokens expire after 24 hours
- File uploads are limited to 5MB
- Email verification is implemented but requires email service configuration

## 🤝 Contributing

This is an academic project. For improvements or bug fixes:

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Submit a pull request

## 📄 License

This project is for academic purposes.

## 👨‍💻 Author

Academic Project - Task Management System

## 🎓 Academic Requirements

This project includes:
- Complete backend implementation with Spring Boot
- Complete frontend implementation with React
- MongoDB database integration
- RESTful API design
- Modern UI/UX design
- Security implementation
- Documentation (Swagger)
- README files

## 🐛 Troubleshooting

### Backend won't start
- Check if MongoDB is running
- Verify MongoDB connection string in `application.properties`
- Check if port 8081 is available

### Frontend won't start
- Make sure Node.js 18+ is installed
- Run `npm install` again
- Check if port 3000 is available
- Verify backend is running on port 8081

### API calls failing
- Verify backend is running
- Check CORS configuration
- Verify JWT token is being sent in headers
- Check browser console for errors

---

**Happy Task Managing! 📋✨**
