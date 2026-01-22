# ClaimWise Backend API Documentation

## 🚀 Demo Implementation Complete

This backend implementation covers **5 core modules** for the demo session:

### ✅ Implemented Features

1. **Authentication Module**
   - Login (Admin/Policyholder)
   - Logout
   - Forgot Password
   - Reset Password
   - Update Password

2. **Policy Management Module**
   - Get all policies
   - Get policy by ID
   - Create policy (with rules)
   - Update policy by ID
   - Delete policy by ID

3. **Rule Catalog Module**
   - Get all rules
   - Get rule by ID
   - Create rule
   - Update rule
   - Delete rule

---

## 📋 API Endpoints

### 🔐 Authentication APIs

#### 1. Login
```http
POST http://localhost:8080/api/v1/auth/login
Content-Type: application/json

{
  "email": "admin@claimwise.com",
  "password": "admin123"
}
```

**Response:**
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "demo-jwt-token-xxxxx",
    "tokenType": "Bearer",
    "email": "admin@claimwise.com",
    "role": "ADMIN",
    "policyholderId": null,
    "firstName": "Admin",
    "lastName": "User"
  },
  "timestamp": "2026-01-15T10:30:00"
}
```

#### 2. Logout
```http
POST http://localhost:8080/api/v1/auth/logout
Authorization: Bearer {token}
```

#### 3. Forgot Password
```http
POST http://localhost:8080/api/v1/auth/forgot-password
Content-Type: application/json

{
  "email": "john.doe@example.com"
}
```

#### 4. Reset Password
```http
POST http://localhost:8080/api/v1/auth/reset-password
Content-Type: application/json

{
  "token": "reset-token-here",
  "newPassword": "newPassword123"
}
```

#### 5. Update Password
```http
PUT http://localhost:8080/api/v1/auth/update-password
Content-Type: application/json
X-User-Email: john.doe@example.com

{
  "currentPassword": "password123",
  "newPassword": "newPassword456"
}
```

---

### 📄 Policy APIs

#### 1. Get All Policies
```http
GET http://localhost:8080/api/v1/policies
```

**Response:**
```json
{
  "success": true,
  "message": "Policies retrieved successfully",
  "data": [
    {
      "id": 1,
      "policyNumber": "POL-12345678",
      "policyName": "Individual Health Insurance",
      "policyType": "INDIVIDUAL",
      "coverageAmount": 500000.00,
      "premiumAmount": 12000.00,
      "description": "Comprehensive health coverage for individuals",
      "benefits": "Hospitalization, Day care procedures",
      "exclusions": "Cosmetic surgery, Self-inflicted injuries",
      "minAge": 18,
      "maxAge": 65,
      "policyTerm": 1,
      "isActive": true,
      "createdAt": "2026-01-15T10:00:00",
      "rules": [
        {
          "id": 1,
          "ruleCode": "RULE001",
          "ruleName": "Age Limit Check",
          "description": "Policyholder age must be between min and max age",
          "ruleType": "ELIGIBILITY",
          "ruleCondition": "age >= minAge AND age <= maxAge",
          "isActive": true
        }
      ]
    }
  ],
  "timestamp": "2026-01-15T10:30:00"
}
```

#### 2. Get Policy by ID
```http
GET http://localhost:8080/api/v1/policies/1
```

#### 3. Create Policy
```http
POST http://localhost:8080/api/v1/admin/policies
Content-Type: application/json

{
  "policyName": "Premium Health Plan",
  "policyType": "INDIVIDUAL",
  "coverageAmount": 800000,
  "premiumAmount": 18000,
  "description": "Premium health insurance with extended coverage",
  "benefits": "Hospitalization, OPD, Dental, Vision",
  "exclusions": "Cosmetic procedures",
  "minAge": 21,
  "maxAge": 60,
  "policyTerm": 2,
  "ruleIds": [1, 2, 3]
}
```

#### 4. Update Policy
```http
PUT http://localhost:8080/api/v1/admin/policies/1
Content-Type: application/json

{
  "policyName": "Updated Individual Health Insurance",
  "policyType": "INDIVIDUAL",
  "coverageAmount": 600000,
  "premiumAmount": 15000,
  "description": "Updated coverage",
  "minAge": 18,
  "maxAge": 70,
  "policyTerm": 1,
  "ruleIds": [1, 3]
}
```

#### 5. Delete Policy
```http
DELETE http://localhost:8080/api/v1/admin/policies/1
```

---

### 📋 Rule Catalog APIs

#### 1. Get All Rules
```http
GET http://localhost:8080/api/v1/admin/policies/rules
```

#### 2. Get Rule by ID
```http
GET http://localhost:8080/api/v1/admin/policies/rules/1
```

#### 3. Create Rule
```http
POST http://localhost:8080/api/v1/admin/policies/rules
Content-Type: application/json

{
  "ruleCode": "RULE006",
  "ruleName": "Ambulance Cover",
  "description": "Ambulance charges covered up to Rs. 2000 per hospitalization",
  "ruleType": "BENEFIT",
  "ruleCondition": "ambulanceCharges <= 2000"
}
```

#### 4. Update Rule
```http
PUT http://localhost:8080/api/v1/admin/policies/rules/1
Content-Type: application/json

{
  "ruleCode": "RULE001",
  "ruleName": "Updated Age Limit Check",
  "description": "Updated description",
  "ruleType": "ELIGIBILITY",
  "ruleCondition": "age >= minAge AND age <= maxAge"
}
```

#### 5. Delete Rule
```http
DELETE http://localhost:8080/api/v1/admin/policies/rules/1
```

---

## 🗄️ Database Schema

### Tables Created:
1. **users** - User authentication
2. **policies** - Policy catalog
3. **policy_rules** - Rules catalog
4. **policy_rule_mappings** - Policy-Rule relationships

---

## 🧪 Sample Data

### Test Credentials:

**Admin:**
- Email: `admin@claimwise.com`
- Password: `admin123`

**Policyholder 1:**
- Email: `john.doe@example.com`
- Password: `password123`
- Policyholder ID: `CW-2025-0001`

**Policyholder 2:**
- Email: `jane.smith@example.com`
- Password: `password123`
- Policyholder ID: `CW-2025-0002`

### Pre-loaded Policies:
1. Individual Health Insurance - `POL-12345678`
2. Family Floater Plan - `POL-23456789`
3. Senior Citizen Health Plan - `POL-34567890`
4. Critical Illness Plan - `POL-45678901`

### Pre-loaded Rules:
1. RULE001 - Age Limit Check
2. RULE002 - Pre-existing Condition
3. RULE003 - Maximum Coverage Limit
4. RULE004 - Room Rent Limit
5. RULE005 - Waiting Period

---

## 🚀 Running the Application

### Prerequisites:
- Java 21
- MySQL 8.0+
- Maven 3.8+

### Steps:

1. **Start MySQL Server**
```bash
# The application will auto-create database 'claimwise_db'
```

2. **Update Database Credentials** (if needed)
Edit `src/main/resources/application.yml`:
```yaml
datasource:
  username: your_username
  password: your_password
```

3. **Build and Run**
```bash
# Clean and build
mvn clean install

# Run application
mvn spring-boot:run
```

4. **Access Application**
- API Base URL: `http://localhost:8080/api/v1`
- Swagger UI: `http://localhost:8080/swagger-ui.html`

---

## 📦 Project Structure

```
com.cts.claimwise/
├── config/              # Configuration classes
├── controller/          # REST Controllers
│   ├── auth/           # Authentication endpoints
│   └── policy/         # Policy & Rule endpoints
├── dto/                # Data Transfer Objects
│   ├── request/
│   └── response/
├── entity/             # JPA Entities
├── enums/              # Enumerations
├── exception/          # Exception handlers
├── repository/         # JPA Repositories
└── service/            # Business logic
    ├── auth/
    └── policy/
```

---

## ✅ Features Implemented

### ✓ Authentication
- [x] Login with role-based response
- [x] Logout
- [x] Forgot password with token generation
- [x] Reset password with token validation
- [x] Update password with current password check

### ✓ Policy Management
- [x] View all policies with rules
- [x] View single policy with details
- [x] Create policy with rule association
- [x] Update policy with rule modification
- [x] Soft delete policy

### ✓ Rule Catalog
- [x] View all rules
- [x] View single rule
- [x] Create rule
- [x] Update rule
- [x] Soft delete rule

### ✓ Cross-Cutting Concerns
- [x] Global exception handling
- [x] Input validation
- [x] CORS configuration
- [x] Logging
- [x] JPA auditing (createdAt, updatedAt)

---

## 🔧 Technology Stack

- **Framework:** Spring Boot 4.0.1
- **Language:** Java 21
- **Database:** MySQL 8.0
- **ORM:** Spring Data JPA / Hibernate
- **Build Tool:** Maven
- **Validation:** Jakarta Validation
- **Logging:** SLF4J + Logback
- **API Documentation:** SpringDoc OpenAPI

---

## 📝 Notes for Demo

1. **Security is simplified** - No JWT validation for demo purposes
2. **Passwords are plain text** - Use BCrypt in production
3. **All endpoints are public** - Add authentication for production
4. **Sample data auto-loads** - Check data.sql file

---

## 🎯 Next Steps (Post-Demo)

1. Implement JWT authentication properly
2. Add BCrypt password encoding
3. Complete remaining user stories (claims, approvals, payouts)
4. Add comprehensive unit tests
5. Implement caching
6. Add API rate limiting
7. Set up production database migrations (Flyway)
8. Add comprehensive logging
9. Implement audit trail
10. Add API documentation with Swagger annotations

---

## 🐛 Troubleshooting

### Database Connection Issues:
```bash
# Check MySQL is running
mysql -u root -p

# Create database manually if needed
CREATE DATABASE claimwise_db;
```

### Port Already in Use:
```bash
# Change port in application.yml
server:
  port: 8081
```

### Build Errors:
```bash
# Clean Maven cache
mvn clean
rm -rf ~/.m2/repository
mvn install
```

---

**Built for ClaimWise Demo Session - January 2026**
