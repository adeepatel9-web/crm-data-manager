package com.crm;

import com.crm.access.AccessManager;
import com.crm.model.Customer;
import com.crm.service.CustomerService;
import com.crm.validation.CustomerValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class CRMTest {

    private CustomerService service;
    private CustomerValidator validator;
    private AccessManager accessManager;

    @BeforeEach
    void setUp() {
        service = new CustomerService();
        validator = new CustomerValidator();
        accessManager = new AccessManager();
    }

    // --- Validation Tests ---

    @Test
    void testValidCustomerPassesValidation() {
        Customer c = new Customer("1", "Jane Doe", "jane@example.com", "4161234567", "user");
        assertTrue(validator.isValid(c));
    }

    @Test
    void testInvalidEmailFailsValidation() {
        Customer c = new Customer("2", "John", "not-an-email", "4161234567", "user");
        List<String> errors = validator.validate(c);
        assertTrue(errors.stream().anyMatch(e -> e.contains("email")));
    }

    @Test
    void testInvalidRoleFailsValidation() {
        Customer c = new Customer("3", "Alice", "alice@example.com", "4161234567", "superuser");
        List<String> errors = validator.validate(c);
        assertTrue(errors.stream().anyMatch(e -> e.contains("role")));
    }

    @Test
    void testEmptyNameFailsValidation() {
        Customer c = new Customer("4", "", "bob@example.com", "4161234567", "readonly");
        List<String> errors = validator.validate(c);
        assertTrue(errors.stream().anyMatch(e -> e.contains("Name")));
    }

    // --- Access Control Tests ---

    @Test
    void testAdminCanDelete() {
        assertTrue(accessManager.canPerform("admin", "DELETE"));
    }

    @Test
    void testReadonlyCannotCreate() {
        assertFalse(accessManager.canPerform("readonly", "CREATE"));
    }

    @Test
    void testUserCannotDelete() {
        assertFalse(accessManager.canPerform("user", "DELETE"));
    }

    @Test
    void testCheckAccessThrowsForUnauthorized() {
        assertThrows(SecurityException.class, () -> accessManager.checkAccess("readonly", "DELETE"));
    }

    // --- Service Integration Tests ---

    @Test
    void testCreateAndRetrieveCustomer() {
        Customer c = new Customer("5", "Sam Smith", "sam@example.com", "4161234567", "user");
        service.createCustomer("admin", c);
        Optional<Customer> found = service.getCustomer("admin", "5");
        assertTrue(found.isPresent());
        assertEquals("Sam Smith", found.get().getName());
    }

    @Test
    void testReadonlyCannotCreateViaService() {
        Customer c = new Customer("6", "Eve", "eve@example.com", "4161234567", "user");
        assertThrows(SecurityException.class, () -> service.createCustomer("readonly", c));
    }

    @Test
    void testDeleteByAdmin() {
        Customer c = new Customer("7", "Del User", "del@example.com", "4161234567", "user");
        service.createCustomer("admin", c);
        service.deleteCustomer("admin", "7");
        assertTrue(service.getCustomer("admin", "7").isEmpty());
    }
}
