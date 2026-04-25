package com.tekpyramid.tourmanagementcrud.tourpackage.service;

import com.tekpyramid.tourmanagementcrud.tourpackage.dto.packagerequestdto.PackageRequestDto;
import com.tekpyramid.tourmanagementcrud.tourpackage.dto.packageresponsedto.PackageResponseDto;
import jakarta.validation.Valid;
import java.util.List;


public interface TourPackageService {

    PackageResponseDto addPackage(@Valid PackageRequestDto packageRequestDto);

    List<PackageResponseDto> getAllPackages(String sort, boolean desc, int page, int size);

    PackageResponseDto deletePackage(Long id);
}
