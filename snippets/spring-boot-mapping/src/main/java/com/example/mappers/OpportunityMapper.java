package com.example.mappers;

import com.example.entities.Opportunity;
import com.example.records.OpportunityResponse;
import com.example.utilities.MappingUtils;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;

@Mapper(
        componentModel = "spring",
        uses = MappingUtils.class
)
public interface OpportunityMapper {

    @Mapping(target = "id", source = "id", qualifiedByName = "prefixId")
    @Mapping(target = "libelle", source = "name")
    @Mapping(target = "statut", source = "stageName", qualifiedByName = "toStatut")
    @Mapping(target = "montant", source = "amount")
    @Mapping(target = "multibancarise", source = "multibancarise", qualifiedByName = "toBoolean")
    @Mapping(target = "email", source = "email", qualifiedByName = "normalizeEmail")
    OpportunityResponse toDto(Opportunity source);

    List<OpportunityResponse> toDtos(List<Opportunity> sources);
}