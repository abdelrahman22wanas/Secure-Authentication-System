# Secure Authentication System - Development Instructions

## Quick Start

- [ ] **Build the project**: Run `mvn clean install` to download dependencies and compile
- [ ] **Run the application**: Execute `mvn javafx:run` to launch the JavaFX application
- [ ] **Run tests**: Use `mvn test` to verify all security components

## Project Overview

This is a JavaFX Maven application that provides:
- **Secure password hashing** using PBKDF2 with random salt
- **Real-time password strength checking** with visual feedback
- **User registration and authentication** system
- **AES-256 encryption utility** for optional data protection
- **Comprehensive unit tests** for security components

## Key Components

### Security Package (`com.authentication.security`)

1. **PasswordHasher.java**
   - PBKDF2-based password hashing
   - Random salt generation (32 bytes)
   - 65536 iterations for security
   - Constant-time comparison to prevent timing attacks

2. **PasswordStrengthChecker.java**
   - 6-level strength rating system
   - Real-time password validation
   - Pattern detection (sequential chars, repetition)
   - Common password detection
   - Detailed requirements feedback

3. **EncryptionUtility.java**
   - AES-256 symmetric encryption
   - Base64 encoding/decoding
   - Key generation using SecureRandom
   - Encrypt/decrypt operations

4. **AuthenticationService.java**
   - User registration management
   - Secure login authentication
   - Password change functionality
   - Session management

### UI Package (`com.authentication.ui`)

- **LoginController.java**: JavaFX UI with tabbed login/registration interface

### App Package (`com.authentication.app`)

- **SecureAuthApp.java**: Main JavaFX Application entry point

## Development Tasks

### To Build and Run
```bash
mvn clean install          # Build with dependencies
mvn javafx:run            # Run the JavaFX application
```

### To Run Tests
```bash
mvn test                   # Run all unit tests
mvn test -Dtest=PasswordHasherTest    # Run specific test
```

### To Package
```bash
mvn package               # Create JAR file
java -jar target/secure-auth-system-1.0.0-shaded.jar  # Run JAR
```

## Dependencies

- **JavaFX 21.0.1**: UI framework
- **Bouncy Castle**: Cryptography library
- **Apache Commons Codec**: Base64 operations
- **SLF4J**: Logging
- **JUnit 4**: Testing framework

## Features Implemented

✅ Password Hashing (PBKDF2)  
✅ Password Strength Checking  
✅ Secure Login System  
✅ Encryption Utility (AES-256)  
✅ JavaFX GUI  
✅ User Registration  
✅ Session Management  
✅ Unit Tests  
✅ Logging

## Code Structure

```
src/
├── main/java/com/authentication/
│   ├── app/SecureAuthApp.java
│   ├── security/ (4 security utility classes)
│   └── ui/LoginController.java
└── test/java/com/authentication/security/ (4 test classes)
```

## Configuration

The application uses SLF4J for logging. Default configuration outputs to console at INFO level.

## Security Best Practices Implemented

- ✅ PBKDF2 password hashing (not MD5/SHA1)
- ✅ Random salt for each password
- ✅ High iteration count (65536)
- ✅ Constant-time comparison to prevent timing attacks
- ✅ AES-256 encryption for sensitive data
- ✅ SecureRandom for cryptographic operations
- ✅ Security logging and auditing
- ✅ Password strength validation

## Next Steps

1. Build and run the application
2. Test the registration form with various password strengths
3. Verify login functionality
4. Run unit tests to validate security components
5. Review code comments for implementation details
