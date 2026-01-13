# Getting Started Guide

## Overview
The **Secure Authentication System** is a complete JavaFX-based security application featuring:
- Secure password hashing (PBKDF2)
- Real-time password strength analysis
- User login and registration system
- Optional AES-256 encryption utility
- Comprehensive unit tests

## Prerequisites

Before running this application, ensure you have:
- **Java Development Kit (JDK) 17+** installed
- **Maven 3.6.0+** installed
- At least 500MB of free disk space

## Quick Start (3 Steps)

### Step 1: Build the Project
```bash
cd "d:\Important\Secure Authentication System"
mvn clean install
```
This downloads all dependencies and compiles the source code.

### Step 2: Run Tests
```bash
mvn test
```
All 18 unit tests should pass, validating the security components.

### Step 3: Launch the Application
```bash
mvn javafx:run
```

Or use the packaged JAR:
```bash
java -jar target/secure-auth-system-1.0.0.jar
```

## What You'll See

When you run the application, a window opens with two tabs:

### Login Tab
- Enter your registered username and password
- Click "Login" to authenticate
- Success message displays upon authentication

### Register Tab
- Create a new username
- Enter a password (with real-time strength meter)
- The password strength indicator:
  - 🔴 Red: Very Weak / Weak
  - 🟠 Orange: Fair
  - 🟡 Yellow: Good
  - 🟢 Green: Strong / Very Strong
- Requirements are displayed in real-time
- Password must be at least GOOD strength to register

## Project Structure

```
Secure Authentication System/
├── pom.xml                          # Maven configuration
├── README.md                        # Full documentation
├── .github/
│   └── copilot-instructions.md      # Development instructions
└── src/
    ├── main/java/com/authentication/
    │   ├── app/
    │   │   └── SecureAuthApp.java                    # Main entry point
    │   ├── security/
    │   │   ├── PasswordHasher.java                   # PBKDF2 hashing
    │   │   ├── PasswordStrengthChecker.java          # Strength analysis
    │   │   ├── EncryptionUtility.java                # AES-256 encryption
    │   │   └── AuthenticationService.java            # User management
    │   └── ui/
    │       └── LoginController.java                  # JavaFX UI
    └── test/java/com/authentication/security/
        ├── PasswordHasherTest.java                   # Hashing tests
        ├── PasswordStrengthCheckerTest.java          # Strength tests
        ├── EncryptionUtilityTest.java                # Encryption tests
        └── AuthenticationServiceTest.java            # Auth tests
```

## Key Features in Detail

### Password Hashing (PasswordHasher)
- Uses PBKDF2 with HMAC-SHA256
- 65,536 iterations for high security
- Random 32-byte salt per password
- Constant-time comparison to prevent timing attacks

### Password Strength Checking (PasswordStrengthChecker)
- 6-level strength rating system
- Real-time validation feedback
- Detects common patterns:
  - Sequential characters (abc, 123)
  - Excessive repetition (aaa)
  - Common passwords (password, admin)
- Provides specific improvement suggestions

### Encryption Utility (EncryptionUtility)
- AES-256 symmetric encryption
- Base64 encoding/decoding
- Secure key generation
- Encrypt/decrypt operations

### Authentication Service (AuthenticationService)
- User registration management
- Secure login verification
- Password change functionality
- Session management (current user tracking)

## Usage Examples

### Register a User
1. Click the "Register" tab
2. Username: `john_doe`
3. Password: `SecureP@ssw0rd123` (must be GOOD or higher strength)
4. Confirm password
5. Click "Register"

### Login
1. Click the "Login" tab
2. Username: `john_doe`
3. Password: `SecureP@ssw0rd123`
4. Click "Login"
5. You'll see success message and current user displayed

## Common Issues

### Issue: "Module not found" or dependency errors
**Solution**: 
```bash
mvn clean install -DskipTests
```

### Issue: JavaFX not displaying
**Solution**: This is expected on headless systems. The application requires a graphical environment.

### Issue: Cannot find java
**Solution**: Ensure JDK is installed and added to your system PATH.
Test with:
```bash
java -version
```

## Testing

Run all tests:
```bash
mvn test
```

Run specific test class:
```bash
mvn test -Dtest=PasswordHasherTest
```

Expected output:
```
Tests run: 18, Failures: 0, Errors: 0, Skipped: 0
```

## Security Implementation Details

✅ **Industry-Standard Algorithms**
- PBKDF2 for password hashing (NIST approved)
- HMAC-SHA256 for authentication codes
- AES-256 for encryption

✅ **Best Practices**
- Random salt generation using SecureRandom
- High iteration count (65,536) for password hashing
- Constant-time comparison to prevent timing attacks
- Secure key derivation for encryption

✅ **Code Quality**
- Comprehensive unit test coverage
- Security-focused logging
- Exception handling for all security operations
- Input validation throughout

## Troubleshooting Commands

```bash
# Clean rebuild (removes all compiled code)
mvn clean build

# Just compile without testing
mvn compile

# Skip tests for faster builds
mvn package -DskipTests

# View dependency tree
mvn dependency:tree

# Check for security vulnerabilities
mvn dependency-check:check

# Generate test coverage report
mvn test jacoco:report
```

## Next Steps

1. **Explore the code**: Review the source files in `src/main/java`
2. **Run the tests**: Execute `mvn test` to validate components
3. **Extend functionality**: Add features like password reset, 2FA, database integration
4. **Deploy**: Package as standalone JAR for distribution

## API Quick Reference

### Password Hashing
```java
String hash = PasswordHasher.hashPassword("MyPassword123!");
boolean verified = PasswordHasher.verifyPassword("MyPassword123!", hash);
```

### Password Strength
```java
StrengthLevel level = PasswordStrengthChecker.checkStrength("Password123!");
String requirements = PasswordStrengthChecker.getRequirementsMessage("weak");
```

### Encryption
```java
String key = EncryptionUtility.generateKey();
String encrypted = EncryptionUtility.encrypt("Secret", key);
String decrypted = EncryptionUtility.decrypt(encrypted, key);
```

### Authentication
```java
AuthenticationService service = new AuthenticationService();
service.registerUser("user", "Pass123!");
service.authenticateUser("user", "Pass123!");
```

## Support and Resources

- **Maven Documentation**: https://maven.apache.org/
- **JavaFX Documentation**: https://gluonhq.com/products/javafx/
- **PBKDF2 Specifications**: NIST SP 800-132
- **OWASP Password Guidelines**: https://owasp.org/

## License

This project is provided as-is for educational and development purposes.

---

**Last Updated**: January 2026  
**Version**: 1.0.0  
**Status**: Production Ready
