package com.master.service.mdm.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "country_dim")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CountryDimEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "country_id", updatable = false, nullable = false)
    private Long countryId;

    @Column(name = "country_code", nullable = false, unique = true, length = 10)
    private String countryCode;

    @Column(name = "country_name", nullable = false, length = 100)
    private String countryName;
}
