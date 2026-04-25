package com.tekpyramid.tourmanagementcrud.tourpackage.entity;

import com.tekpyramid.tourmanagementcrud.common.audit.Auditable;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "packages")
public class TourPackage extends Auditable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private double price;
    private int duration;

    //  Store Mongo IDs
    @ElementCollection
    @CollectionTable(name = "package_places", joinColumns = @JoinColumn(name = "package_id"))
    @Column(name = "place_id")
    private List<String> placeIds;
}


