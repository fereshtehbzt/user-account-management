package com.useraccountmanagement.service;

import com.useraccountmanagement.entity.UserAccount;
import com.useraccountmanagement.exception.InvalidCurrentPasswordException;
import com.useraccountmanagement.exception.SamePasswordException;
import com.useraccountmanagement.exception.WeakPasswordException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserAccountServiceTest {
    private UserAccountService userAccountService;
    private UserAccount userAccount;

    @BeforeEach
    void setUp() {
        userAccount = new UserAccount("fereshtehbahmani", "12345678", true);
        userAccountService = new UserAccountService(userAccount);
    }

    @Test
    void testChangePassword() {
        userAccountService.changePassword(userAccount.getPassword(), "74185296");
        assertEquals(userAccount.getPassword(), "74185296");

    }

    @Test
    @DisplayName("should throws exception when current password is invalid in change password process.")
    void shouldThrowsExceptionWhenCurrentPasswordIsInvalidInChangePassword() {
        assertThrows(InvalidCurrentPasswordException.class, () -> userAccountService.changePassword("478596123", "745425"));

    }

    @Test
    @DisplayName("should throws exception when password length is less than 8 characters in change password process")
    void shouldThrowsExceptionWhenPasswordLengthIsLessThan8CharactersInChangePassword() {
        assertThrows(WeakPasswordException.class, () -> userAccountService.changePassword("12345678", "1234567"));

    }

    @Test
    @DisplayName("should throws exception when current password is equals with new password in change password process")
    void shouldThrowsExceptionWhenCurrentPasswordIsEqualsWithNewPasswordInChangePassword() {
        assertThrows(SamePasswordException.class, () -> userAccountService.changePassword("12345678", "12345678"));
    }

    @Test
    void testDeactivateAccount() {
        userAccountService.deactivateAccount(userAccount);
        assertFalse(userAccount.isActive());
    }

    @Test
    void testActivateAccount(){
        userAccountService.activateAccount(userAccount);
        assertTrue(userAccount.isActive());
    }
    @Test
    void testisLoginAllowed(){
        assertTrue(userAccountService.isLoginAllowed("12345678"));
    }


}