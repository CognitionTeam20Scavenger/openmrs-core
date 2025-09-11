# OpenMRS Test Pattern Consolidation Playbook

## Overview

This playbook provides comprehensive procedures for consolidating test patterns in the OpenMRS codebase to improve consistency and ease of contribution for new developers. It addresses standardization of base test classes, authentication patterns, naming conventions, and common test utilities.

## Current State Analysis

### Test Structure Inventory
- **Total Test Files**: 349+ test files identified across the codebase
- **Base Classes in Use**:
  - `BaseContextSensitiveTest` (JUnit 5) - ✅ Current standard
  - `BaseWebContextSensitiveTest` (JUnit 5) - ✅ Current standard for web tests
  - `BaseModuleContextSensitiveTest` (JUnit 5) - ✅ Current standard for module tests
  - `BaseContextSensitiveTest` (JUnit 4) - ❌ Deprecated, needs migration
  - `BaseModuleContextSensitiveTest` (JUnit 4) - ❌ Deprecated, needs migration

### Identified Inconsistencies
1. **Mixed JUnit Versions**: Tests using both JUnit 4 and JUnit 5 base classes
2. **Authentication Patterns**: Hardcoded credentials vs. standardized `getCredentials()` method
3. **Naming Conventions**: Some tests don't follow "should" prefix requirement
4. **Setup Patterns**: Inconsistent use of `@SkipBaseSetup` annotation

## Standardization Procedures

### 1. Base Test Class Migration

#### 1.1 Audit Current Usage
```bash
# Find all test files and their base classes
find . -name "*Test.java" -exec grep -l "extends.*Test" {} \; > test_files.txt

# Identify deprecated base class usage
grep -r "extends BaseContextSensitiveTest" --include="*.java" api/src/test/ | grep -v jupiter
grep -r "extends BaseModuleContextSensitiveTest" --include="*.java" api/src/test/ | grep -v jupiter
```

#### 1.2 Migration Mapping
| Current (Deprecated) | Target (JUnit 5) | Use Case |
|---------------------|------------------|----------|
| `org.openmrs.test.BaseContextSensitiveTest` | `org.openmrs.test.jupiter.BaseContextSensitiveTest` | Core API tests |
| `org.openmrs.test.BaseModuleContextSensitiveTest` | `org.openmrs.test.jupiter.BaseModuleContextSensitiveTest` | Module tests |
| `org.openmrs.web.test.BaseWebContextSensitiveTest` | `org.openmrs.web.test.jupiter.BaseWebContextSensitiveTest` | Web layer tests |

#### 1.3 Migration Steps
1. **Update Import Statement**:
   ```java
   // Before
   import org.openmrs.test.BaseContextSensitiveTest;
   
   // After
   import org.openmrs.test.jupiter.BaseContextSensitiveTest;
   ```

2. **Update JUnit Annotations**:
   ```java
   // Before (JUnit 4)
   import org.junit.Test;
   import org.junit.Before;
   
   @Test
   public void shouldDoSomething() { ... }
   
   @Before
   public void setup() { ... }
   
   // After (JUnit 5)
   import org.junit.jupiter.api.Test;
   import org.junit.jupiter.api.BeforeEach;
   
   @Test
   public void shouldDoSomething() { ... }
   
   @BeforeEach
   public void setup() { ... }
   ```

3. **Update Assertion Imports**:
   ```java
   // Before
   import static org.junit.Assert.*;
   
   // After
   import static org.junit.jupiter.api.Assertions.*;
   ```

### 2. Authentication Pattern Standardization

#### 2.1 Current Anti-Pattern
```java
// ❌ Hardcoded credentials (found in 15+ files)
Context.authenticate("admin", "test");
Context.logout();
Context.authenticate("admin", "test");
```

#### 2.2 Standard Pattern
```java
// ✅ Use inherited getCredentials() method
Context.authenticate(getCredentials());

// ✅ For logout and re-authentication
Context.logout();
Context.authenticate(getCredentials());
```

#### 2.3 Migration Procedure
1. **Search for hardcoded authentication**:
   ```bash
   grep -r 'Context\.authenticate("' --include="*.java" api/src/test/
   ```

2. **Replace with standardized pattern**:
   - Replace `Context.authenticate("admin", "test")` with `Context.authenticate(getCredentials())`
   - Replace `Context.authenticate("username", "password")` with custom credentials if needed

3. **For custom authentication needs**:
   ```java
   // Custom user authentication
   Credentials customCredentials = new UsernamePasswordCredentials("testuser", "password");
   Context.logout();
   Context.authenticate(customCredentials);
   ```

### 3. Test Method Naming Convention

#### 3.1 Enforcement Mechanism
The codebase already has validation in `OpenmrsTestsTest.shouldStartWithShould()` that enforces the "should" prefix requirement.

#### 3.2 Standard Pattern
```java
// ❌ Non-compliant naming
@Test
public void testUserCreation() { ... }

@Test
public void createUserTest() { ... }

@Test
public void userCreationWorks() { ... }

// ✅ Compliant naming
@Test
public void shouldCreateUserWithValidData() { ... }

@Test
public void shouldThrowExceptionForInvalidInput() { ... }

@Test
public void shouldReturnNullWhenUserNotFound() { ... }
```

#### 3.3 Migration Steps
1. **Identify non-compliant methods**:
   ```bash
   # The existing test will fail if methods don't start with "should"
   mvn test -Dtest=OpenmrsTestsTest#shouldStartWithShould
   ```

2. **Rename methods systematically**:
   - Focus on behavior description
   - Use clear, descriptive names
   - Follow pattern: `should[Action][Condition]`

### 4. Test Data Setup Patterns

#### 4.1 Standard Setup (Default)
```java
public class MyServiceTest extends BaseContextSensitiveTest {
    // Automatically inherits:
    // - Standard dataset loading
    // - Authentication as admin
    // - Database setup/cleanup
    
    @Test
    public void shouldPerformStandardOperation() {
        // Test implementation
    }
}
```

#### 4.2 Custom Setup with @SkipBaseSetup
```java
@SkipBaseSetup
public class CustomSetupTest extends BaseContextSensitiveTest {
    
    @BeforeEach
    public void customSetup() {
        // Load specific dataset
        executeDataSet("org/openmrs/api/include/CustomTest.xml");
        
        // Authenticate with specific user
        Context.authenticate(getCredentials());
    }
    
    @Test
    public void shouldWorkWithCustomData() {
        // Test implementation
    }
}
```

#### 4.3 When to Use @SkipBaseSetup
- Tests that need empty database
- Tests with specific authentication requirements
- Tests that load custom datasets only
- Performance-critical tests that don't need standard data

## Test Utility Classes Design

### 1. TestAuthenticationHelper

```java
package org.openmrs.test.util;

import org.openmrs.api.context.Context;
import org.openmrs.api.context.Credentials;
import org.openmrs.api.context.UsernamePasswordCredentials;

/**
 * Utility class for standardized test authentication patterns
 */
public class TestAuthenticationHelper {
    
    /**
     * Authenticate as admin user using standard credentials
     */
    public static void authenticateAsAdmin() {
        Context.authenticate(new UsernamePasswordCredentials("admin", "test"));
    }
    
    /**
     * Authenticate with custom credentials
     */
    public static void authenticateAsUser(String username, String password) {
        Context.authenticate(new UsernamePasswordCredentials(username, password));
    }
    
    /**
     * Logout current user and authenticate with new credentials
     */
    public static void logoutAndAuthenticate(Credentials credentials) {
        Context.logout();
        Context.authenticate(credentials);
    }
    
    /**
     * Logout current user and authenticate as admin
     */
    public static void logoutAndAuthenticateAsAdmin() {
        Context.logout();
        authenticateAsAdmin();
    }
}
```

### 2. TestDataHelper

```java
package org.openmrs.test.util;

import org.openmrs.Patient;
import org.openmrs.Person;
import org.openmrs.PersonName;
import org.openmrs.User;
import org.openmrs.api.context.Context;
import org.openmrs.test.jupiter.BaseContextSensitiveTest;

/**
 * Utility class for common test data creation patterns
 */
public class TestDataHelper {
    
    /**
     * Load standard test dataset
     */
    public static void loadStandardDataset(BaseContextSensitiveTest test) {
        test.executeDataSet("org/openmrs/include/standardTestDataset.xml");
    }
    
    /**
     * Create a test user with standard pattern
     */
    public static User createTestUser(String username, String password) {
        User user = new User();
        user.setUsername(username);
        user.setSystemId(username + "_system");
        
        Person person = new Person();
        PersonName name = new PersonName();
        name.setGivenName("Test");
        name.setFamilyName("User");
        person.addName(name);
        user.setPerson(person);
        
        return Context.getUserService().createUser(user, password);
    }
    
    /**
     * Create a test patient with standard pattern
     */
    public static Patient createTestPatient() {
        Patient patient = new Patient();
        
        PersonName name = new PersonName();
        name.setGivenName("Test");
        name.setFamilyName("Patient");
        patient.addName(name);
        
        return Context.getPatientService().savePatient(patient);
    }
}
```

## Implementation Strategy

### Phase 1: Foundation (Week 1-2)
1. **Create utility classes**:
   - Implement `TestAuthenticationHelper`
   - Implement `TestDataHelper`
   - Add to test classpath

2. **Update documentation**:
   - Create developer onboarding guide
   - Document test writing best practices
   - Create migration checklist

### Phase 2: High-Priority Migration (Week 3-4)
1. **Identify critical test files**:
   - Core service tests (UserServiceTest, AdministrationServiceTest, etc.)
   - Frequently modified tests
   - Tests used as examples by new developers

2. **Migrate systematically**:
   - Update base class imports
   - Standardize authentication patterns
   - Fix naming convention violations

### Phase 3: Bulk Migration (Week 5-8)
1. **Automated migration where possible**:
   - Script common pattern replacements
   - Batch update import statements
   - Validate with existing test suite

2. **Manual review for complex cases**:
   - Tests with custom setup requirements
   - Tests with special authentication needs
   - Module-specific test patterns

### Phase 4: Enforcement (Week 9-10)
1. **CI/CD Integration**:
   - Ensure `OpenmrsTestsTest` runs in CI
   - Add checkstyle rules for test patterns
   - Create pre-commit hooks

2. **Code review guidelines**:
   - Update review checklist
   - Train reviewers on new patterns
   - Document common review feedback

## Migration Checklist

### For Each Test File:
- [ ] **Base Class**: Extends appropriate JUnit 5 base class
- [ ] **Imports**: Uses JUnit 5 imports (`org.junit.jupiter.api.*`)
- [ ] **Naming**: All test methods start with "should"
- [ ] **Authentication**: Uses `getCredentials()` or utility methods
- [ ] **Setup**: Proper use of `@SkipBaseSetup` when needed
- [ ] **Annotations**: Uses JUnit 5 annotations (`@Test`, `@BeforeEach`, etc.)
- [ ] **Assertions**: Uses JUnit 5 assertions (`org.junit.jupiter.api.Assertions.*`)

### Validation Commands:
```bash
# Run naming convention validation
mvn test -Dtest=OpenmrsTestsTest#shouldStartWithShould

# Run full test suite to ensure no regressions
mvn test

# Check for deprecated imports
grep -r "import org.junit.Test" --include="*.java" api/src/test/
grep -r "import org.junit.Assert" --include="*.java" api/src/test/
```

## Common Patterns and Examples

### 1. Service Test Pattern
```java
public class MyServiceTest extends BaseContextSensitiveTest {
    
    private MyService myService;
    
    @BeforeEach
    public void setup() {
        myService = Context.getService(MyService.class);
    }
    
    @Test
    public void shouldReturnValidResultForValidInput() {
        // Arrange
        String validInput = "test";
        
        // Act
        String result = myService.processInput(validInput);
        
        // Assert
        assertNotNull(result);
        assertEquals("processed_test", result);
    }
}
```

### 2. Authentication Test Pattern
```java
public class SecurityTest extends BaseContextSensitiveTest {
    
    @Test
    public void shouldRequireAuthenticationForSecureOperation() {
        // Test with authenticated user
        Context.authenticate(getCredentials());
        assertTrue(myService.secureOperation());
        
        // Test without authentication
        Context.logout();
        assertThrows(APIAuthenticationException.class, 
                    () -> myService.secureOperation());
    }
}
```

### 3. Custom Data Test Pattern
```java
@SkipBaseSetup
public class CustomDataTest extends BaseContextSensitiveTest {
    
    @BeforeEach
    public void setupCustomData() {
        executeDataSet("org/openmrs/api/include/CustomDataTest.xml");
        Context.authenticate(getCredentials());
    }
    
    @Test
    public void shouldWorkWithCustomDataset() {
        // Test implementation using custom data
    }
}
```

## Validation and Quality Assurance

### Automated Validation
1. **Existing Test**: `OpenmrsTestsTest.shouldStartWithShould()` validates naming
2. **CI Integration**: Ensure test runs on every PR
3. **Static Analysis**: Add checkstyle rules for test patterns

### Manual Review Points
- Consistent use of base classes
- Proper authentication patterns
- Appropriate use of `@SkipBaseSetup`
- Clear, descriptive test method names
- Proper test data setup and cleanup

## Success Metrics

### Quantitative Metrics
- [ ] 100% of tests follow naming convention (validated by existing test)
- [ ] 0 usage of deprecated JUnit 4 base classes
- [ ] <5% of tests use hardcoded authentication
- [ ] All new tests use standardized patterns

### Qualitative Metrics
- [ ] Reduced onboarding time for new contributors
- [ ] Consistent test patterns across all modules
- [ ] Improved test maintainability
- [ ] Better test documentation and examples

## Troubleshooting Guide

### Common Migration Issues

#### 1. Import Resolution Problems
**Problem**: IDE cannot resolve JUnit 5 imports
**Solution**: 
- Ensure JUnit 5 is in test dependencies
- Update IDE settings to prefer JUnit 5
- Clear IDE caches and reimport project

#### 2. Authentication Failures
**Problem**: Tests fail after authentication pattern changes
**Solution**:
- Verify `getCredentials()` method is available in base class
- Check that user exists in test dataset
- Ensure proper session management

#### 3. Dataset Loading Issues
**Problem**: Tests fail after adding `@SkipBaseSetup`
**Solution**:
- Add explicit dataset loading in `@BeforeEach` method
- Ensure authentication after dataset loading
- Verify dataset file paths are correct

### Getting Help
- Review existing test patterns in core service tests
- Check `BaseContextSensitiveTest` documentation
- Consult with OpenMRS development team
- Reference this playbook for standard patterns

## Conclusion

This playbook provides a comprehensive approach to consolidating test patterns in OpenMRS. By following these procedures systematically, the codebase will achieve:

- **Consistency**: All tests follow the same patterns and conventions
- **Maintainability**: Standardized utilities reduce code duplication
- **Accessibility**: Clear patterns make it easier for new developers to contribute
- **Quality**: Automated validation ensures ongoing compliance

The migration should be approached incrementally, with careful validation at each step to ensure no regressions are introduced. The existing test suite provides a strong foundation for validation, and the proposed utility classes will further improve the developer experience.
