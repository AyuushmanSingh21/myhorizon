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
    private int centerId;

    @Column(name = "center_code", nullable = false, length = 50, unique = true)
    private String centerCode;

    @Column(name = "center_name", length = 45)
    private String centerName;

    @Column(name = "city_id")
    private Integer cityId;

    @Column(name = "city_name", length = 100)
    private String cityName;

    @Column(name = "state_name", length = 100)
    private String stateName;

    @Column(name = "country_name", length = 100)
    private String countryName;

    @Column(name = "zip_code", nullable = false)
    private int zipCode;

    @Column(name = "created_by", length = 5, insertable = false)
    private String createdBy;

    @Column(name = "updated_by", length = 5, insertable = false)
    private String updatedBy;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @Column(name = "updated_date")
    private LocalDateTime updatedDate;
}