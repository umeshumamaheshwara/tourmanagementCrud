package com.tekpyramid.tourmanagementcrud.tourpackage.service.tourpackageimpl;

import com.tekpyramid.tourmanagementcrud.common.exception.PackageNotFoundException;
import com.tekpyramid.tourmanagementcrud.common.exception.UserNotFoundException;
import com.tekpyramid.tourmanagementcrud.place.entity.Place;
import com.tekpyramid.tourmanagementcrud.place.repository.PlaceRepository;
import com.tekpyramid.tourmanagementcrud.tourpackage.dto.packagerequestdto.PackageRequestDto;
import com.tekpyramid.tourmanagementcrud.tourpackage.dto.packageresponsedto.PackageResponseDto;
import com.tekpyramid.tourmanagementcrud.tourpackage.entity.TourPackage;
import com.tekpyramid.tourmanagementcrud.tourpackage.repository.TourPackageRepository;
import com.tekpyramid.tourmanagementcrud.tourpackage.service.TourPackageService;
import com.tekpyramid.tourmanagementcrud.user.dto.userResponseDto.UserResponseDto;
import com.tekpyramid.tourmanagementcrud.user.entity.User;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class TourPackageServiceImpl implements TourPackageService {

    private final TourPackageRepository tourPackageRepository;
    private final PlaceRepository repository;

    @Override
    public PackageResponseDto addPackage(PackageRequestDto dto) {

        log.info("Adding new package: {}", dto.getName());

        //  1. Fetch places from MongoDB
        List<Place> places = repository.findAllById(dto.getPlaceIds());

        //  2. Validate
        if (places.size() != dto.getPlaceIds().size()) {
            throw new RuntimeException("Invalid place IDs provided");
        }

        //  3. Map DTO → Entity
        TourPackage tourPackage = new TourPackage();
        tourPackage.setName(dto.getName());
        tourPackage.setDescription(dto.getDescription());
        tourPackage.setPrice(dto.getPrice());
        tourPackage.setDuration(dto.getDuration());

        //  Store only IDs
        tourPackage.setPlaceIds(dto.getPlaceIds());

        //  4. Save in MySQL
        TourPackage savedPackage = tourPackageRepository.save(tourPackage);

        log.info("Package saved with id: {}", savedPackage.getId());

        //  5. Convert to response
        return mapToResponse(savedPackage);
    }

        @Override
        public List<PackageResponseDto> getAllPackages(String sort, boolean desc, int page, int size) {

            // Step 1: Sorting + Pagination
            Sort sorting = desc ? Sort.by(sort).descending() : Sort.by(sort).ascending();
            Pageable pageable = PageRequest.of(page - 1, size, sorting);

            // Step 2: Fetch packages from MySQL
            Page<TourPackage> packagePage = tourPackageRepository.findAll(pageable);
            List<TourPackage> packages = packagePage.getContent();

            log.info("Fetched {} packages from DB", packagePage.getTotalElements());

            // Step 3: Collect all placeIds (important 🔥)
            List<String> allPlaceIds = packages.stream()
                    .flatMap(pkg -> pkg.getPlaceIds().stream())
                    .distinct()
                    .collect(Collectors.toList());

            // Step 4: Fetch all places in ONE query (MongoDB)
            List<Place> places = repository.findAllById(allPlaceIds);

            // Step 5: Convert to Map (id → name)
            Map<String, String> placeMap = places.stream()
                    .collect(Collectors.toMap(Place::getId, Place::getName));

            // Step 6: Convert packages → DTO
            return packages.stream()
                    .map(pkg -> {
                        PackageResponseDto dto = new PackageResponseDto();

                        // Copy basic fields
                        BeanUtils.copyProperties(pkg, dto);

                        // Map placeIds → placeNames
                        List<String> placeNames = pkg.getPlaceIds().stream()
                                .map(placeMap::get)
                                .collect(Collectors.toList());

                        dto.setPlaces(placeNames);

                        return dto;
                    })
                    .collect(Collectors.toList());
        }

    @Transactional
    @Override
    public PackageResponseDto deletePackage(Long id) {

        TourPackage existing = tourPackageRepository.findById(id)
                .orElseThrow(() -> new PackageNotFoundException("Package not found"));

        log.warn("Deleting TourPackage with id: {}", id);

        PackageResponseDto response = mapToResponse(existing);

        tourPackageRepository.delete(existing);

        return response;
    }


    //  Mapping method
    private PackageResponseDto mapToResponse(TourPackage tourPackage) {

        PackageResponseDto response = new PackageResponseDto();

        response.setId(tourPackage.getId());
        response.setName(tourPackage.getName());
        response.setDescription(tourPackage.getDescription());
        response.setPrice(tourPackage.getPrice());
        response.setDuration(tourPackage.getDuration());

        //  Fetch from Mongo
        List<Place> places = repository.findAllById(tourPackage.getPlaceIds());

        List<String> placeNames = places.stream()
                .map(Place::getName)
                .collect(Collectors.toList());

        response.setPlaces(placeNames);

        return response;
    }
}