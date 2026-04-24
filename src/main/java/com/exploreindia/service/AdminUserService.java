package com.exploreindia.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.exploreindia.entity.UserReg;
import com.exploreindia.exception.ResourceNotFoundException;
import com.exploreindia.repository.RegisterRepo;

@Service
public class AdminUserService {

    @Autowired
    private RegisterRepo userRepository;

    public List<UserReg> getAllCustomers() {
        return userRepository.findByRole("user");
    }

    public UserReg getCustomerById(int uid) {
        return userRepository.findByUidAndRole(uid, "user")
                .orElseThrow(() -> new ResourceNotFoundException("User not found or not a customer with id: " + uid));
    }

    public UserReg blockOrUnblockCustomer(int uid, boolean block) {
        UserReg user = getCustomerById(uid);
        user.setBlocked(block);
        return userRepository.save(user);
    }
}
