package com.exploreindia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.exploreindia.entity.UserReg;
import com.exploreindia.service.AdminUserService;

@RestController
@RequestMapping("/admin/users")
@CrossOrigin("*") // Allow frontend (like Angular/React) to access API
public class AdminUserController {

    @Autowired
    private AdminUserService adminUserService;

    @GetMapping
    public ResponseEntity<List<UserReg>> getAllCustomers() {
        return ResponseEntity.ok(adminUserService.getAllCustomers());
    }

    @GetMapping("/{uid}")
    public ResponseEntity<UserReg> getCustomerById(@PathVariable int uid) {
        return ResponseEntity.ok(adminUserService.getCustomerById(uid));
    }

    @PutMapping("/{uid}/block")
    public ResponseEntity<UserReg> blockOrUnblockCustomer(
            @PathVariable int uid,
            @RequestParam boolean block) {
        return ResponseEntity.ok(adminUserService.blockOrUnblockCustomer(uid, block));
    }
}
