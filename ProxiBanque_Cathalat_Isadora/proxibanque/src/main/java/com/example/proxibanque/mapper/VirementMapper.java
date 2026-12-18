package com.example.proxibanque.mapper;

import com.example.proxibanque.dto.VirementDto;
import com.example.proxibanque.entity.Virement;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface VirementMapper {

    VirementDto toDto(Virement virement);
}
