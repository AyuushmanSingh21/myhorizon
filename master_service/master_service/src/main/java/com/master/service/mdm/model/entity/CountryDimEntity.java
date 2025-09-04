package com.master.service.mdm.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "country_dim")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CountryDimEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "country_id", nullable = false)
    private int countryId;

    @Column(name = "country_code", nullable = false, unique = true, length = 50) // match DB
    private String countryCode;

    @Column(name = "country_name", length = 45) // match DB
    private String countryName;
}