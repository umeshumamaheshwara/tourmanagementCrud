package com.tekpyramid.tourmanagementcrud.tourpackage.dto.packageresponsedto;


import lombok.Data;

import java.util.List;

@Data
public class PackageResponseDto {

    private Long id;

    private String name;

    private String description;

    private double price;

    private int duration;

    // Instead of IDs → return readable data
    private List<String> places;
}