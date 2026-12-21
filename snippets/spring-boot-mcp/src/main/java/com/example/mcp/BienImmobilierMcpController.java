
package com.example.mcp;

import com.example.enums.TypeBien;
import com.example.records.BienImmobilierRequestDto;
import com.example.records.BienImmobilierResponseDto;
import com.example.services.BienImmobilierService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
public class BienImmobilierMcpController {

    private final BienImmobilierService bienImmobilierService;

    @McpTool(
            name = "rechercher_tous_les_biens",
            description = "Retourne tous les biens immobiliers disponibles."
    )
    public List<BienImmobilierResponseDto> findAll() {
        return bienImmobilierService.findAll();
    }

    @McpTool(
            name = "rechercher_bien_par_id",
            description = "Recherche un bien immobilier par son identifiant."
    )
    public BienImmobilierResponseDto findById(
            @McpToolParam(description = "Identifiant du bien immobilier", required = true)
            Long id
    ) {
        return bienImmobilierService.findById(id);
    }

    @McpTool(
            name = "rechercher_biens_par_ville",
            description = "Recherche les biens immobiliers situés dans une ville."
    )
    public List<BienImmobilierResponseDto> findByVille(
            @McpToolParam(description = "Ville recherchée", required = true)
            String ville
    ) {
        return bienImmobilierService.findByVille(ville);
    }

    @McpTool(
            name = "rechercher_biens_par_type",
            description = "Recherche les biens immobiliers par type."
    )
    public List<BienImmobilierResponseDto> findByType(
            @McpToolParam(description = "Type du bien immobilier", required = true)
            TypeBien typeBien
    ) {
        return bienImmobilierService.findByType(typeBien);
    }

    @McpTool(
            name = "rechercher_biens_par_budget",
            description = "Recherche les biens immobiliers dans une fourchette de prix en MAD."
    )
    public List<BienImmobilierResponseDto> findByPrixBetween(
            @McpToolParam(description = "Prix minimum en MAD", required = true)
            BigDecimal prixMin,

            @McpToolParam(description = "Prix maximum en MAD", required = true)
            BigDecimal prixMax
    ) {
        return bienImmobilierService.findByPrixBetween(prixMin, prixMax);
    }

    @McpTool(
            name = "rechercher_biens_par_ville_et_type",
            description = "Recherche les biens selon une ville et un type."
    )
    public List<BienImmobilierResponseDto> findByVilleAndType(
            @McpToolParam(description = "Ville recherchée", required = true)
            String ville,

            @McpToolParam(description = "Type du bien immobilier", required = true)
            TypeBien typeBien
    ) {
        return bienImmobilierService.findByVilleAndType(ville, typeBien);
    }

    @McpTool(
            name = "creer_bien_immobilier",
            description = "Crée un nouveau bien immobilier à partir des informations fournies."
    )
    public BienImmobilierResponseDto create(
            @McpToolParam(description = "Informations du bien immobilier", required = true)
            BienImmobilierRequestDto request
    ) {
        return bienImmobilierService.create(request);
    }
}
