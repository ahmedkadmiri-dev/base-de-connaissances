
package com.example.specifications;

import com.example.entities.BienImmobilier;
import com.example.records.BienImmobilierSearchCriteria;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public final class BienImmobilierSpecification {

    private BienImmobilierSpecification() {}

    public static Specification<BienImmobilier> rechercher(
            BienImmobilierSearchCriteria criteria) {

        return (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            if (criteria.reference() != null &&
                    !criteria.reference().isBlank()) {

                predicates.add(
                    cb.equal(root.get("reference"), criteria.reference())
                );
            }

            if (criteria.titre() != null &&
                    !criteria.titre().isBlank()) {

                predicates.add(
                    cb.like(
                        cb.lower(root.get("titre")),
                        "%" + criteria.titre().toLowerCase() + "%"
                    )
                );
            }

            if (criteria.typeBien() != null) {
                predicates.add(
                    cb.equal(root.get("typeBien"), criteria.typeBien())
                );
            }

            if (criteria.prixMin() != null) {
                predicates.add(
                    cb.greaterThanOrEqualTo(
                        root.get("prix"), criteria.prixMin()
                    )
                );
            }

            if (criteria.prixMax() != null) {
                predicates.add(
                    cb.lessThanOrEqualTo(
                        root.get("prix"), criteria.prixMax()
                    )
                );
            }

            if (criteria.superficieMin() != null) {
                predicates.add(
                    cb.greaterThanOrEqualTo(
                        root.get("superficie"), criteria.superficieMin()
                    )
                );
            }

            if (criteria.superficieMax() != null) {
                predicates.add(
                    cb.lessThanOrEqualTo(
                        root.get("superficie"), criteria.superficieMax()
                    )
                );
            }

            if (criteria.nombreChambres() != null) {
                predicates.add(
                    cb.equal(
                        root.get("nombreChambres"),
                        criteria.nombreChambres()
                    )
                );
            }

            if (criteria.nombreSallesBain() != null) {
                predicates.add(
                    cb.equal(
                        root.get("nombreSallesBain"),
                        criteria.nombreSallesBain()
                    )
                );
            }

            if (criteria.ville() != null &&
                    !criteria.ville().isBlank()) {

                predicates.add(
                    cb.like(
                        cb.lower(root.get("ville")),
                        "%" + criteria.ville().toLowerCase() + "%"
                    )
                );
            }

            if (criteria.adresse() != null &&
                    !criteria.adresse().isBlank()) {

                predicates.add(
                    cb.like(
                        cb.lower(root.get("adresse")),
                        "%" + criteria.adresse().toLowerCase() + "%"
                    )
                );
            }

            if (criteria.dateCreationMin() != null) {
                predicates.add(
                    cb.greaterThanOrEqualTo(
                        root.get("dateCreation"),
                        criteria.dateCreationMin()
                    )
                );
            }

            if (criteria.dateCreationMax() != null) {
                predicates.add(
                    cb.lessThanOrEqualTo(
                        root.get("dateCreation"),
                        criteria.dateCreationMax()
                    )
                );
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
