package com.master.service.mdm.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "city_dim")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CityDimEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "city_id")
    private Long cityId;

    @Column(name = "city_code", nullable = false, length = 10, unique = true)
    private String cityCode;

    @Column(name = "city_name", nullable = false, length = 100)
    private String cityName;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "state_id", nullable = false)
    private StateDimEntity state;
}