package com.example.entities;

import com.example.enums.TypeBien;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "BIEN_IMMOBILIER")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BienImmobilier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String reference;

    @Column(nullable = false)
    private String titre;

    @Column(length = 2000)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeBien typeBien;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal prix;

    @Column(nullable = false)
    private Double superficie;

    private Integer nombreChambres;

    private Integer nombreSallesBain;

    private String ville;

    private String adresse;

    private LocalDateTime dateCreation;

    @OneToMany(
            mappedBy = "bien",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    private List<BienImage> images = new ArrayList<>();
}
