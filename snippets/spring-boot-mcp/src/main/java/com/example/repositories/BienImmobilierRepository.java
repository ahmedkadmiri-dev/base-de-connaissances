package com.example.repositories;

import com.example.entities.BienImmobilier;
import com.example.enums.TypeBien;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface BienImmobilierRepository extends JpaRepository<BienImmobilier, Long> {

    List<BienImmobilier> findByVilleContainingIgnoreCase(String ville);

    List<BienImmobilier> findByTypeBien(TypeBien typeBien);

    List<BienImmobilier> findByPrixBetween(
            BigDecimal prixMin,
            BigDecimal prixMax
    );

    List<BienImmobilier> findByVilleContainingIgnoreCaseAndTypeBien(
            String ville,
            TypeBien typeBien
    );

}
