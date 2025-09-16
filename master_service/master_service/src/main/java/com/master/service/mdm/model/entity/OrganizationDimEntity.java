package com.master.service.mdm.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "organization_dim")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrganizationDimEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "organization_id")
    private Integer organizationId;

    @Column(name = "organization_name", nullable = false, unique = true)
    private String organizationName;
}