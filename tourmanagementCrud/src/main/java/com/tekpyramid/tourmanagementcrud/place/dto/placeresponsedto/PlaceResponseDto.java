package com.tekpyramid.tourmanagementcrud.place.dto.placeresponsedto;


import lombok.Data;

@Data
public class PlaceResponseDto {

    private String id;

    private String name;
    private String location;
    private Double price;
    private String description;

    // Instead of sending image, send URL to fetch it
    private String imageUrl;
}