# Quick Test Guide - Data.sql Fix

## ✅ Changes Applied Successfully

### Files Modified:
1. **application.yml** - Added `data-locations: classpath:data.sql`
2. **data.sql** - Added explicit IDs and `ON DUPLICATE KEY UPDATE` clauses

## 🚀 How to Test Now

### Option 1: Quick Test (Recommended)
```powershell
# Navigate to project directory
cd C:\Users\2457353\Downloads\backend\backend

# Start the application (this will automatically compile)
mvn spring-boot:run
```

### Option 2: Use Your Start Script
```powershell
.\start-backend.bat
```

## 🔍 What to Look For in Console

When the application starts, you should see:

```
✓ Hibernate DDL creation/update statements
✓ ScriptUtils: Executing SQL script from URL [classpath:data.sql]
✓ INSERT statements being executed
✓ No errors about duplicate keys or foreign key constraints
```

## ✅ Verify Data Was Inserted

### Method 1: Check Application Logs
Look for lines like:
```
Hibernate: insert into users (id, email, password, ...) values (1, 'admin@claimwise.com', ...)
Hibernate: insert into policy_rules (id, rule_code, ...) values (1, 'RULE001', ...)
```

### Method 2: Query the Database
Open MySQL Workbench or command line:
```sql
USE claimwise_db;

-- Check all tables
SELECT COUNT(*) as user_count FROM users;                    -- Expected: 3
SELECT COUNT(*) as rule_count FROM policy_rules;             -- Expected: 5
SELECT COUNT(*) as policy_count FROM policies;               -- Expected: 4
SELECT COUNT(*) as mapping_count FROM policy_rule_mappings;  -- Expected: 12

-- View sample data
SELECT * FROM users;
SELECT * FROM policy_rules;
SELECT * FROM policies;
```

## 📋 Expected Results

### Users Table (3 rows)
| ID | Email | Role | First Name | Last Name |
|----|-------|------|------------|-----------|
| 1 | admin@claimwise.com | ADMIN | Admin | User |
| 2 | john.doe@example.com | POLICYHOLDER | John | Doe |
| 3 | jane.smith@example.com | POLICYHOLDER | Jane | Smith |

### Policy Rules Table (5 rows)
| ID | Rule Code | Rule Name |
|----|-----------|-----------|
| 1 | RULE001 | Age Limit Check |
| 2 | RULE002 | Pre-existing Condition |
| 3 | RULE003 | Maximum Coverage Limit |
| 4 | RULE004 | Room Rent Limit |
| 5 | RULE005 | Waiting Period |

### Policies Table (4 rows)
| ID | Policy Number | Policy Name | Policy Type | Coverage |
|----|---------------|-------------|-------------|----------|
| 1 | POL-12345678 | Individual Health Insurance | INDIVIDUAL | 500,000 |
| 2 | POL-23456789 | Family Floater Plan | FAMILY | 1,000,000 |
| 3 | POL-34567890 | Senior Citizen Health Plan | SENIOR_CITIZEN | 300,000 |
| 4 | POL-45678901 | Critical Illness Plan | CRITICAL_ILLNESS | 2,000,000 |

### Policy Rule Mappings Table (12 rows)
Mappings between policies and applicable rules

## ⚠️ If Data Still Doesn't Insert

### 1. Check MySQL is Running
```powershell
# Check if MySQL service is running
Get-Service -Name MySQL* | Select-Object Name, Status
```

### 2. Verify Database Connection
- Host: localhost:3306
- Database: claimwise_db
- Username: root
- Password: root

### 3. Enable More Detailed Logging
The application.yml already has DEBUG logging enabled for:
- `com.cts.claimwise: DEBUG`
- `org.hibernate.SQL: DEBUG`
- `org.hibernate.type.descriptor.sql.BasicBinder: TRACE`

Look for error messages in the console output.

### 4. Check for Errors in Logs
Common issues:
- ❌ Foreign key constraint violations
- ❌ Duplicate key errors (should be handled by ON DUPLICATE KEY UPDATE)
- ❌ Table doesn't exist (Hibernate should create them first)
- ❌ Data type mismatches

### 5. Clear Everything and Start Fresh
```sql
-- In MySQL
DROP DATABASE IF EXISTS claimwise_db;
CREATE DATABASE claimwise_db;
```

Then restart your Spring Boot application.

## 🎯 Key Improvements Made

1. **Explicit IDs**: All INSERT statements now include explicit ID values for predictable foreign key references
2. **Idempotent Scripts**: `ON DUPLICATE KEY UPDATE` allows re-running without errors
3. **Proper Timing**: `defer-datasource-initialization: true` ensures tables are created before data insertion
4. **Explicit Path**: `data-locations: classpath:data.sql` tells Spring exactly where to find the SQL script

## 📝 Notes

- The application can now be restarted multiple times without data insertion errors
- If you need to reset data, simply drop and recreate the database
- Password encryption: The passwords in data.sql are plain text. Consider using BCrypt for production

