package com.example.proxibanque.mapper;

import com.example.proxibanque.dto.PlacementDto;
import com.example.proxibanque.entity.Placement;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface PlacementMapper {

    PlacementDto toDto(Placement placement);
}
