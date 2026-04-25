package com.tekpyramid.tourmanagementcrud.place.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tekpyramid.tourmanagementcrud.common.commonResponse.CommonResponse;
import com.tekpyramid.tourmanagementcrud.place.dto.internal.ImageDto;
import com.tekpyramid.tourmanagementcrud.place.dto.placereuestdto.PlaceRequestDto;
import com.tekpyramid.tourmanagementcrud.place.service.PlaceService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@AllArgsConstructor
@Slf4j
@RequestMapping("/places")
public class PlaceController {

    private final PlaceService placeService;



    @PostMapping(value = "/add", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<CommonResponse> addPlace(
            @RequestPart("place") String placeJson,
            @RequestPart("image") MultipartFile image) throws Exception {

        log.info("API: Add Place is called");

        ObjectMapper objectMapper = new ObjectMapper();

        PlaceRequestDto placeRequestDto = objectMapper.readValue(placeJson, PlaceRequestDto.class);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                new CommonResponse(false,
                        "Place inserted successfully",
                        placeService.addPlaces(placeRequestDto, image)));
    }


    @GetMapping("/allPlaces")
    public ResponseEntity<CommonResponse> getAllPlaces(@RequestParam(defaultValue = "id") String sort,
                                                       @RequestParam(defaultValue = "false") boolean desc,
                                                       @RequestParam(defaultValue = "1") int page,
                                                       @RequestParam(defaultValue = "10") int size) {

        log.info("API: Get All Places");

        return ResponseEntity.ok(new CommonResponse(false,
                        "Places fetched successfully",
                        placeService.getAllPlaces(sort, desc, page, size)));
        }


    @GetMapping("/image/{id}")
    public ResponseEntity<byte[]> getImage(@PathVariable String id) {

        ImageDto imageDto = placeService.getImageByPlaceId(id);

        return ResponseEntity.ok()
                .contentType(MediaType.valueOf(imageDto.getContentType()))
                .body(imageDto.getImage());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CommonResponse> deletePlace(@PathVariable String id) {

        log.info("API: Delete Place with id {}", id);

        placeService.deletePlace(id);

        return ResponseEntity.ok(
                new CommonResponse(false,
                        "Place deleted successfully",
                        null));
    }
}

