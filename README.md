# Music Streaming Platform - Full Stack Application

A comprehensive music streaming platform built with Angular frontend and Spring Boot backend, featuring user authentication, song management, file uploads, and more.

## 🚀 Features

### Backend (Spring Boot)
- **User Authentication**: JWT-based authentication with password hashing
- **User Management**: Complete CRUD operations for users
- **Song Management**: Full song lifecycle management
- **File Upload**: Audio file upload with validation
- **Database**: MySQL integration with JPA/Hibernate
- **Security**: Spring Security with JWT tokens
- **API Documentation**: Swagger/OpenAPI documentation
- **Error Handling**: Global exception handling
- **Validation**: Input validation with proper error messages

### Frontend (Angular)
- **Modern UI**: Angular 20.3.0 with responsive design
- **Authentication**: JWT token management
- **User Management**: Login, registration, profile management
- **Song Management**: Browse, search, and manage songs
- **File Upload**: Audio file upload with progress tracking
- **State Management**: Reactive state management with RxJS
- **Error Handling**: Comprehensive error handling
- **Type Safety**: Full TypeScript implementation

## 🛠️ Technology Stack

### Backend
- **Java 21**
- **Spring Boot 3.5.5**
- **Spring Security**
- **Spring Data JPA**
- **MySQL Database**
- **JWT Authentication**
- **Swagger/OpenAPI**
- **Maven**

### Frontend
- **Angular 20.3.0**
- **TypeScript**
- **RxJS**
- **Angular Material (optional)**
- **HTTP Client**

## 📋 Prerequisites

- Java 21 or higher
- Node.js 18 or higher
- MySQL 8.0 or higher
- Maven 3.6 or higher
- Angular CLI 20.3.0 or higher

## 🚀 Quick Start

### Backend Setup

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd ProSong/ProSong/springapp
   ```

2. **Configure Database**
   - Install MySQL
   - Create database: `musicapp`
   - Update `application.properties` with your MySQL credentials

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access API Documentation**
   - Swagger UI: http://localhost:8080/swagger-ui.html
   - API Docs: http://localhost:8080/v3/api-docs

### Frontend Setup

1. **Navigate to frontend directory**
   ```bash
   cd angularapp
   ```

2. **Install dependencies**
   ```bash
   npm install
   ```

3. **Start development server**
   ```bash
   npm start
   ```

4. **Access the application**
   - Frontend: http://localhost:4200

## 🔐 Authentication

### JWT Token Flow
1. User logs in with email/password
2. Backend validates credentials and returns JWT token
3. Frontend stores token and includes it in subsequent requests
4. Backend validates token for protected endpoints

### Default Credentials
- **Admin**: admin@spotify.com / admin123
- **User**: user@example.com / user123

## 📁 Project Structure

```
ProSong/
├── springapp/                 # Backend (Spring Boot)
│   ├── src/main/java/
│   │   └── com/example/springapp/
│   │       ├── config/       # Configuration classes
│   │       ├── controller/   # REST controllers
│   │       ├── dto/          # Data Transfer Objects
│   │       ├── exception/    # Exception handling
│   │       ├── model/        # JPA entities
│   │       ├── repository/   # Data repositories
│   │       ├── service/      # Business logic
│   │       └── util/         # Utility classes
│   └── src/main/resources/
│       └── application.properties
└── angularapp/               # Frontend (Angular)
    └── src/app/
        ├── components/       # Angular components
        ├── models/          # TypeScript interfaces
        ├── services/        # Angular services
        └── ...
```

## 🔧 Configuration

### Backend Configuration
- **Database**: Configure MySQL connection in `application.properties`
- **JWT**: Set JWT secret and expiration time
- **File Upload**: Configure file size limits
- **CORS**: Configure allowed origins

### Frontend Configuration
- **API URL**: Update API base URL in services
- **Authentication**: Configure token storage
- **Error Handling**: Customize error messages

## 🧪 Testing

### Backend Testing
```bash
mvn test
```

### Frontend Testing
```bash
npm test
```

## 📊 API Endpoints

### Authentication
- `POST /api/auth/login` - User login
- `POST /api/auth/register` - User registration

### Users
- `GET /api/users` - Get all users
- `GET /api/users/{id}` - Get user by ID
- `POST /api/users` - Create user
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user

### Songs
- `GET /api/songs` - Get all songs
- `GET /api/songs/{id}` - Get song by ID
- `POST /api/songs` - Create song
- `PUT /api/songs/{id}` - Update song
- `DELETE /api/songs/{id}` - Delete song

### File Upload
- `POST /api/files/upload` - Upload audio file
- `GET /api/files/audio/{filename}` - Get audio file
- `DELETE /api/files/audio/{filename}` - Delete audio file

## 🔒 Security Features

- **Password Hashing**: BCrypt password hashing
- **JWT Authentication**: Secure token-based authentication
- **Input Validation**: Comprehensive input validation
- **CORS Configuration**: Proper CORS setup
- **Error Handling**: Secure error messages

## 🚀 Deployment

### Backend Deployment
1. Build the application: `mvn clean package`
2. Deploy the JAR file to your server
3. Configure production database
4. Set environment variables

### Frontend Deployment
1. Build the application: `ng build --prod`
2. Deploy the `dist` folder to your web server
3. Configure API URL for production

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📝 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🆘 Support

For support, email support@musicapp.com or create an issue in the repository.

## 🔄 Version History

- **v1.0.0** - Initial release with full authentication and song management
- **v1.1.0** - Added file upload functionality
- **v1.2.0** - Enhanced security and error handling
- **v1.3.0** - Added comprehensive API documentation

---

**Built with ❤️ using Angular and Spring Boot**
