package com.example.proxibanque.service;

import com.example.proxibanque.dto.AuditDto;

public interface AuditService {

    AuditDto auditer(Long agenceId);
}
