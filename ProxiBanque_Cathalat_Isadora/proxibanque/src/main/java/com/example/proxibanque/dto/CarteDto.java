package com.example.proxibanque.dto;

import com.example.proxibanque.entity.TypeCarte;

public record CarteDto(String numero, TypeCarte type, boolean active) {
}
