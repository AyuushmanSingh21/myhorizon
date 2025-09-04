package com.master.service.mdm.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "state_dim")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StateDimEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "state_id", updatable = false, nullable = false)
    private int stateId;

    @Column(name = "state_code", nullable = false, length = 50)
    private String stateCode;

    @Column(name = "state_name", length = 45)
    private String stateName;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "country_id", nullable = false)
    private CountryDimEntity country;
}