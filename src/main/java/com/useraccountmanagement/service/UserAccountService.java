package com.useraccountmanagement.service;

import com.useraccountmanagement.entity.UserAccount;
import com.useraccountmanagement.exception.InvalidCurrentPasswordException;
import com.useraccountmanagement.exception.SamePasswordException;
import com.useraccountmanagement.exception.WeakPasswordException;

import java.util.List;

public class UserAccountService {


    private final UserAccount userAccount;

    public UserAccountService(UserAccount userAccount) {
        this.userAccount = userAccount;
    }

    public String changePassword(String oldPassword, String newPassword) {
        if (!oldPassword.equals(userAccount.getPassword())) {
            throw new InvalidCurrentPasswordException("incorrect password.");
        }

        if (newPassword.length() < 8) {
            throw new WeakPasswordException("password must be at least 8 characters.");
        }

        if (oldPassword.equals(newPassword)) {
            throw new SamePasswordException("repetitive password");
        }
        else {
            userAccount.setPassword(newPassword);
        }


        return userAccount.getPassword();
    }

    public void deactivateAccount(UserAccount userAccount) {
        userAccount.setActive(false);
        System.out.println("user account deactivated successfully");

    }

    public void activateAccount(UserAccount userAccount) {
        userAccount.setActive(true);
        System.out.println("user account activated successfully");
    }

    public boolean isLoginAllowed(String password) {
        return userAccount.isActive() && userAccount.getPassword().equals(password);

    }

    public UserAccount getUserAccount() {
        return userAccount;
    }


}
