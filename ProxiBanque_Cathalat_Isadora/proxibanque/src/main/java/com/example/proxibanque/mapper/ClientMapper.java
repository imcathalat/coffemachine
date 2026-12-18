package com.example.proxibanque.mapper;

import com.example.proxibanque.dto.*;
import com.example.proxibanque.entity.CarteBancaire;
import com.example.proxibanque.entity.Client;
import com.example.proxibanque.entity.Compte;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ClientMapper {

    @Mapping(target = "conseillerId", source = "conseiller.id")
    ClientDto toDto(Client client);

    CompteDto toDto(Compte compte);

    CarteDto toDto(CarteBancaire carte);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "conseiller", ignore = true)
    @Mapping(target = "compteCourant", ignore = true)
    @Mapping(target = "compteEpargne", ignore = true)
    @Mapping(target = "cartes", ignore = true)
    @Mapping(target = "placements", ignore = true)
    Client toEntity(ClientCreateDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "conseiller", ignore = true)
    @Mapping(target = "compteCourant", ignore = true)
    @Mapping(target = "compteEpargne", ignore = true)
    @Mapping(target = "cartes", ignore = true)
    @Mapping(target = "placements", ignore = true)
    void updateEntity(@MappingTarget Client entity, ClientUpdateDto dto);
}
