package com.tekpyramid.tourmanagementcrud.tourpackage.dto.packagerequestdto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class PackageRequestDto {

    @NotBlank(message = "Package name is required")
    private String name;

    private String description;

    @Min(value = 1, message = "Price must be greater than 0")
    private double price;

    @Min(value = 1, message = "Duration must be at least 1 day")
    private int duration;

    //  IMPORTANT: String (Mongo ID)
    @NotEmpty(message = "At least one place is required")
    private List<String> placeIds;
}