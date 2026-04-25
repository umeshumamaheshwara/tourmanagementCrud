package com.tekpyramid.tourmanagementcrud.place.service.placeserviceimpl;

import com.tekpyramid.tourmanagementcrud.common.exception.DataFoundException;
import com.tekpyramid.tourmanagementcrud.place.dto.internal.ImageDto;
import com.tekpyramid.tourmanagementcrud.place.dto.placeresponsedto.PlaceResponseDto;
import com.tekpyramid.tourmanagementcrud.place.dto.placereuestdto.PlaceRequestDto;
import com.tekpyramid.tourmanagementcrud.place.entity.Place;
import com.tekpyramid.tourmanagementcrud.place.repository.PlaceRepository;
import com.tekpyramid.tourmanagementcrud.place.service.PlaceService;
import com.tekpyramid.tourmanagementcrud.user.dto.userResponseDto.UserResponseDto;
import com.tekpyramid.tourmanagementcrud.user.entity.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;


@Service
@Slf4j
@RequiredArgsConstructor
public class PlaceServiceImpl implements PlaceService {

    private final PlaceRepository placeRepository;

    @Override
    public PlaceResponseDto addPlaces(PlaceRequestDto placeRequestDto, MultipartFile image) {

        if (image == null || image.isEmpty()) {
            throw new RuntimeException("Image is required");
        }

        try {

            Place place = new Place();

            place.setName(placeRequestDto.getName());
            place.setLocation(placeRequestDto.getLocation());
            place.setPrice(placeRequestDto.getPrice());
            place.setDescription(placeRequestDto.getDescription());

            // Convert file → byte[]
            place.setImage(image.getBytes());

            // Store content type (important for display)
            place.setContentType(image.getContentType());


            Place savedPlace = placeRepository.save(place);

            log.info("Place saved successfully with id: {}", savedPlace.getId());


            PlaceResponseDto response = new PlaceResponseDto();

            response.setId(savedPlace.getId());
            response.setName(savedPlace.getName());
            response.setLocation(savedPlace.getLocation());
            response.setPrice(savedPlace.getPrice());
            response.setDescription(savedPlace.getDescription());

            response.setImageUrl("/places/image/" + savedPlace.getId());

            return response;

        } catch (Exception e) {
            throw new RuntimeException("Failed to save place: " + e.getMessage(), e);
        }
    }


    @Override
    public List<PlaceResponseDto> getAllPlaces(String sort, boolean desc, int page, int size) {

        Sort sorting = desc ? Sort.by(sort).descending() : Sort.by(sort).ascending();

        Pageable pageable = PageRequest.of(page - 1, size, sorting);

        Page<Place> allPlacesPage = placeRepository.findAll(pageable);

        log.info("Fetched {} places from DB", allPlacesPage.getTotalElements());

        return allPlacesPage.getContent()
                .stream()
                .map(place -> {
                    PlaceResponseDto dto = new PlaceResponseDto();
                    BeanUtils.copyProperties(place, dto);

                    // IMPORTANT FIX
                    dto.setImageUrl("/places/image/" + place.getId());

                    return dto;
                })
                .toList();
    }


    public ImageDto getImageByPlaceId(String id) {

        Place place = placeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Place not found with id: " + id));

        if (place.getImage() == null) {
            throw new RuntimeException("Image not found for place id: " + id);
        }

        return new ImageDto(place.getImage(), place.getContentType());
    }

    @Override
    public void deletePlace(String id) {

        if (!placeRepository.existsById(id)) {
            throw new DataFoundException("Place not found with id: " + id);
        }

        placeRepository.deleteById(id);

        log.info("Place deleted successfully with id: {}", id);
    }


}
