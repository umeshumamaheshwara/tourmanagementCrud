package com.tekpyramid.tourmanagementcrud.place.service;


import com.tekpyramid.tourmanagementcrud.place.dto.internal.ImageDto;
import com.tekpyramid.tourmanagementcrud.place.dto.placeresponsedto.PlaceResponseDto;
import com.tekpyramid.tourmanagementcrud.place.dto.placereuestdto.PlaceRequestDto;
import com.tekpyramid.tourmanagementcrud.place.entity.Place;
import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface PlaceService {


    PlaceResponseDto addPlaces(@Valid PlaceRequestDto placeRequestDto, MultipartFile image);

    List<PlaceResponseDto> getAllPlaces(String sort, boolean desc, int page, int size);

    ImageDto getImageByPlaceId(String id);

    void deletePlace(String id);
}
