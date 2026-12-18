package com.example.proxibanque.controller;

import com.example.proxibanque.dto.*;
import com.example.proxibanque.service.ClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ClientDto create(@RequestBody @Valid ClientCreateDto dto) {
        return service.create(dto);
    }

    @GetMapping
    List<ClientDto> clients() {
        return service.allClients();
    }

    @GetMapping("{id}")
    ClientDto client(@PathVariable Long id) {
        return service.oneClient(id);
    }

    @PatchMapping("{id}")
    ClientDto update(@PathVariable Long id, @RequestBody @Valid ClientUpdateDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @PostMapping("{id}/comptes/courant")
    @ResponseStatus(HttpStatus.CREATED)
    ClientDto ouvrirCompteCourant(@PathVariable Long id, @RequestBody @Valid CompteCreateDto dto) {
        return service.ouvrirCompteCourant(id, dto);
    }

    @PostMapping("{id}/comptes/epargne")
    @ResponseStatus(HttpStatus.CREATED)
    ClientDto ouvrirCompteEpargne(@PathVariable Long id, @RequestBody @Valid CompteCreateDto dto) {
        return service.ouvrirCompteEpargne(id, dto);
    }

    @PostMapping("{id}/cartes")
    @ResponseStatus(HttpStatus.CREATED)
    ClientDto emettreCarte(@PathVariable Long id, @RequestBody @Valid CarteCreateDto dto) {
        return service.emettreCarte(id, dto);
    }
}
