package com.example.proxibanque.controller;

import com.example.proxibanque.dto.AuditDto;
import com.example.proxibanque.service.AuditService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("agences")
@RequiredArgsConstructor
public class AuditController {

    private final AuditService service;

    @GetMapping("{id}/audit")
    AuditDto audit(@PathVariable Long id) {
        return service.auditer(id);
    }
}
