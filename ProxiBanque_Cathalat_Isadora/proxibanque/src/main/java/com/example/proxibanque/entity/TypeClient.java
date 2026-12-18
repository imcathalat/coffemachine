package com.example.proxibanque.entity;

import java.math.BigDecimal;

public enum TypeClient {
    PARTICULIER(new BigDecimal("5000")),
    ENTREPRISE(new BigDecimal("50000"));

    /** Découvert maximal toléré lors de l'audit. */
    private final BigDecimal seuilAudit;

    TypeClient(BigDecimal seuilAudit) {
        this.seuilAudit = seuilAudit;
    }

    public BigDecimal getSeuilAudit() {
        return seuilAudit;
    }
}
