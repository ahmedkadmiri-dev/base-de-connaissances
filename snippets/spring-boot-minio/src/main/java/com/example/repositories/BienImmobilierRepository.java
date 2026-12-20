package com.example.repositories;

import com.example.entities.BienImmobilier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BienImmobilierRepository extends JpaRepository<BienImmobilier, Long> {

}
