
package com.example.records;

import com.example.enums.TypeBien;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BienImmobilierSearchCriteria(

    String reference,
    String titre,
    TypeBien typeBien,
    BigDecimal prixMin,
    BigDecimal prixMax,
    Double superficieMin,
    Double superficieMax,
    Integer nombreChambres,
    Integer nombreSallesBain,
    String ville,
    String adresse,
    LocalDateTime dateCreationMin,
    LocalDateTime dateCreationMax

) {}
