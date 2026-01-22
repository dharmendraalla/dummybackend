# 🚀 ClaimWise Backend - Quick Start Guide

## ✅ **Implementation Complete!**

All 5 demo modules have been successfully created and are ready to run!

---

## 📦 **What's Included**

### **Modules Implemented:**
1. ✅ **Authentication** (Login, Logout, Password Management)
2. ✅ **Policy Catalog** (CRUD Operations)
3. ✅ **Rule Management** (Complete Rule Catalog)
4. ✅ **Database Integration** (MySQL with sample data)
5. ✅ **API Documentation** (Postman + Swagger ready)

### **API Endpoints: 16**
- Authentication: 6 endpoints
- Policies: 5 endpoints
- Rules: 5 endpoints

---

## 🚀 **Quick Start (3 Steps)**

### **Step 1: Start MySQL**
Make sure MySQL is running on `localhost:3306`

### **Step 2: Update Credentials** (if needed)
Edit `src/main/resources/application.yml`:
```yaml
datasource:
  username: root
  password: root
```

### **Step 3: Run the Application**

**Windows:**
```bash
# Double-click this file:
start-backend.bat

# OR run manually:
.\mvnw.cmd spring-boot:run
```

**If you face Lombok compilation errors:**
1. Close all IDE windows
2. Delete `target` folder
3. Run: `.\mvnw.cmd clean compile`
4. Run: `.\mvnw.cmd spring-boot:run`

---

## 🧪 **Test the APIs**

### **Quick Browser Test:**
```
http://localhost:8080/api/v1/policies
```

### **Login Test (Postman/cURL):**
```bash
POST http://localhost:8080/api/v1/auth/login

Body:
{
  "email": "admin@claimwise.com",
  "password": "admin123"
}
```

### **Import Postman Collection:**
File: `ClaimWise_API_Collection.postman_collection.json`

---

## 📚 **Documentation**

- **Complete API Guide:** `API_DEMO_GUIDE.md`
- **Implementation Summary:** `IMPLEMENTATION_SUMMARY.md`
- **Postman Collection:** `ClaimWise_API_Collection.postman_collection.json`

---

## 🔐 **Test Credentials**

**Admin:**
- Email: `admin@claimwise.com`
- Password: `admin123`

**Policyholder:**
- Email: `john.doe@example.com`
- Password: `password123`

---

## 📊 **Sample Data**

- **3 Users** (1 Admin + 2 Policyholders)
- **4 Policies** (Individual, Family, Senior Citizen, Critical Illness)
- **5 Rules** (Age limits, Coverage limits, Waiting periods, etc.)

---

## ⚠️ **Common Issues & Solutions**

### **Issue: Lombok Compilation Error**
```
[ERROR] cannot find symbol: method getPolicyName()
```

**Solution:**
1. Verify `pom.xml` has correct Lombok config (already done ✅)
2. Close IDE completely
3. Delete `target` folder manually
4. Run: `.\mvnw.cmd clean compile`

### **Issue: Database Connection Failed**
```
[ERROR] Communications link failure
```

**Solution:**
1. Check MySQL is running: `mysql -u root -p`
2. Verify credentials in `application.yml`
3. Create database: `CREATE DATABASE claimwise_db;`

### **Issue: Port Already in Use**
```
[ERROR] Port 8080 was already in use
```

**Solution:**
Change port in `application.yml`:
```yaml
server:
  port: 8081
```

---

## 🎯 **Demo Endpoints**

### **1. Authentication**
```
POST /api/v1/auth/login
POST /api/v1/auth/logout
POST /api/v1/auth/forgot-password
POST /api/v1/auth/reset-password
PUT  /api/v1/auth/update-password
```

### **2. Policies (Public)**
```
GET  /api/v1/policies
GET  /api/v1/policies/{id}
```

### **3. Policies (Admin)**
```
POST   /api/v1/admin/policies
PUT    /api/v1/admin/policies/{id}
DELETE /api/v1/admin/policies/{id}
```

### **4. Rules (Admin)**
```
GET    /api/v1/admin/policies/rules
GET    /api/v1/admin/policies/rules/{id}
POST   /api/v1/admin/policies/rules
PUT    /api/v1/admin/policies/rules/{id}
DELETE /api/v1/admin/policies/rules/{id}
```

---

## 📁 **Project Structure**

```
backend/
├── src/main/java/com/cts/claimwise/
│   ├── config/          ← Configuration classes
│   ├── controller/      ← REST Controllers
│   │   ├── auth/       ← Authentication endpoints
│   │   └── policy/     ← Policy & Rule endpoints
│   ├── dto/            ← Request/Response DTOs
│   ├── entity/         ← JPA Entities
│   ├── enums/          ← Enumerations
│   ├── exception/      ← Error handling
│   ├── repository/     ← Data access
│   └── service/        ← Business logic
├── src/main/resources/
│   ├── application.yml  ← Main config
│   └── data.sql        ← Sample data
└── pom.xml             ← Dependencies
```

---

## 🎉 **Ready for Demo!**

✅ All modules implemented
✅ Database configured
✅ Sample data loaded
✅ API documentation ready
✅ Postman collection included

---

## 📞 **Need Help?**

1. Check `IMPLEMENTATION_SUMMARY.md` for complete details
2. Review `API_DEMO_GUIDE.md` for API documentation
3. Verify all files exist in the structure above
4. Ensure MySQL is running on port 3306

---

**Status: ✅ READY FOR DEMO PRESENTATION**

**Built for: ClaimWise Insurance Platform**  
**Date: January 2026**
