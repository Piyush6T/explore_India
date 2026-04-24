package com.exploreindia.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.exploreindia.entity.ContactMessage;
import com.exploreindia.service.ContactMessageService;

@RestController
@RequestMapping("/admin/contacts")
@CrossOrigin
public class AdminContactController {

    @Autowired
    private ContactMessageService service;

    @GetMapping
    public ResponseEntity<List<ContactMessage>> getAllMessages() {
        return ResponseEntity.ok(service.getAllMessages());
    }
}
