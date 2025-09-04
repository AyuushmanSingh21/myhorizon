package com.master.service.mdm.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "center_dim")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CenterDimEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "center_id")
    private Long centerId;

    @Column(name = "center_code", nullable = false, length = 10, unique = true)
    private String centerCode;

    @Column(name = "center_name", nullable = false, length = 100)
    private String centerName;

//  @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @Column(name = "city_id", nullable = true)
    private int cityId;

    @Column(name = "city_name", nullable = true)
    private String cityName;

    @Column(name = "state_name", nullable = true)
    private String stateName;

    @Column(name = "country_name", nullable = true)
    private String countryName;

    @Column(name = "zip_code", length = 10)
    private String zipCode;

    @Column(name = "created_by", nullable = false)
    private Long createdBy;

    @Column(name = "updated_by", nullable = false)
    private Long updatedBy;

    @Column(name = "created_date", nullable = false)
    private LocalDateTime createdDate;

    @Column(name = "updated_date", nullable = false)
    private LocalDateTime updatedDate;
}