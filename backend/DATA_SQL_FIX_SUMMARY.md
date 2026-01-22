# Data.sql Fix Summary

## Issues Identified and Fixed

### 1. **Configuration Issue - Execution Timing**
**Problem:** The `defer-datasource-initialization` property was already set to `true` in the JPA configuration, but the `data-locations` was not explicitly specified in the SQL init section.

**Solution:** Added explicit `data-locations: classpath:data.sql` in the `spring.sql.init` section to ensure Spring Boot finds and executes the SQL script.

### 2. **Data.sql Primary Key Issue**
**Problem:** The INSERT statements in `data.sql` were not specifying IDs for the records. This caused issues with:
- Foreign key references in the `policy_rule_mappings` table
- Unpredictable auto-generated IDs
- Potential duplicate key errors on application restarts

**Solution:** 
- Added explicit ID values to all INSERT statements
- Added `ON DUPLICATE KEY UPDATE` clauses to handle re-runs without errors
- Ensured proper ordering: Users → Rules → Policies → Mappings

### 3. **Changes Made**

#### application.yml
```yaml
spring:
  sql:
    init:
      mode: always
      continue-on-error: true
      data-locations: classpath:data.sql  # <-- Added this line
```

#### data.sql
- All INSERT statements now explicitly specify IDs
- Added `ON DUPLICATE KEY UPDATE` to make the script idempotent
- This ensures the script can run multiple times without errors

## How to Test

### Step 1: Clean Database (Optional but Recommended)
```sql
DROP DATABASE IF EXISTS claimwise_db;
CREATE DATABASE claimwise_db;
```

### Step 2: Rebuild the Application
```powershell
cd C:\Users\2457353\Downloads\backend\backend
mvn clean compile
```

### Step 3: Start the Application
```powershell
mvn spring-boot:run
```

Or use your existing start script:
```powershell
.\start-backend.bat
```

### Step 4: Verify Data Insertion
Watch the console logs for:
- Hibernate creating tables
- SQL statements from data.sql being executed
- No errors related to duplicate keys or foreign key constraints

You should see output like:
```
Hibernate: insert into users (id, email, password, role, ...) values (1, 'admin@claimwise.com', ...)
Hibernate: insert into policy_rules (id, rule_code, ...) values (1, 'RULE001', ...)
...
```

### Step 5: Verify in Database
Connect to MySQL and run:
```sql
USE claimwise_db;
SELECT COUNT(*) FROM users;           -- Should return 3
SELECT COUNT(*) FROM policy_rules;    -- Should return 5
SELECT COUNT(*) FROM policies;        -- Should return 4
SELECT COUNT(*) FROM policy_rule_mappings; -- Should return 12
```

## Expected Data

### Users (3 records)
- ID 1: Admin user (admin@claimwise.com)
- ID 2: John Doe (john.doe@example.com)
- ID 3: Jane Smith (jane.smith@example.com)

### Rules (5 records)
- RULE001: Age Limit Check
- RULE002: Pre-existing Condition
- RULE003: Maximum Coverage Limit
- RULE004: Room Rent Limit
- RULE005: Waiting Period

### Policies (4 records)
- POL-12345678: Individual Health Insurance
- POL-23456789: Family Floater Plan
- POL-34567890: Senior Citizen Health Plan
- POL-45678901: Critical Illness Plan

### Policy-Rule Mappings (12 records)
Various mappings between policies and their applicable rules

## Troubleshooting

### If data is still not inserting:

1. **Check logs for SQL errors:**
   - Look for "Error executing SQL script" messages
   - Check for constraint violations

2. **Verify configuration:**
   ```yaml
   spring.jpa.defer-datasource-initialization: true
   spring.sql.init.mode: always
   ```

3. **Check file location:**
   - Ensure `data.sql` is in `src/main/resources/`
   - After rebuild, verify it's copied to `target/classes/`

4. **Database connection:**
   - Verify MySQL is running on localhost:3306
   - Verify credentials (root/root)
   - Ensure database exists

5. **Clear compiled files:**
   ```powershell
   mvn clean
   ```

## Notes

- The `ON DUPLICATE KEY UPDATE` clauses allow the application to restart multiple times without errors
- If you need to reset data, drop and recreate the database
- The `continue-on-error: true` setting allows the application to start even if some SQL statements fail
- All timestamps use `NOW()` which works with MySQL

