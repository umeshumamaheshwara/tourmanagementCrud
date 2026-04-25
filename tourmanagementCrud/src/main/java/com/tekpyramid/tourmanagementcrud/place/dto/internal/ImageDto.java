package com.tekpyramid.tourmanagementcrud.place.dto.internal;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ImageDto {

    private byte[] image;
    private String contentType;

}