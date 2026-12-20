package com.example.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "BIEN_IMAGE")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BienImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;

    private String objectName;

    private String contentType;

    private Long size;

    @ManyToOne
    @JoinColumn(name = "bien_id")
    private BienImmobilier bien;
}