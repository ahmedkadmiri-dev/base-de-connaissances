package com.example.repositories;

import com.example.entities.BienImmobilier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface BienImmobilierRepository
        extends JpaRepository<BienImmobilier, Long>,
        JpaSpecificationExecutor<BienImmobilier> {

}
