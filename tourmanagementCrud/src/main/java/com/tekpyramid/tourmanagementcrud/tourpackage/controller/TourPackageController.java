package com.tekpyramid.tourmanagementcrud.tourpackage.controller;


import com.tekpyramid.tourmanagementcrud.common.commonResponse.CommonResponse;
import com.tekpyramid.tourmanagementcrud.tourpackage.dto.packagerequestdto.PackageRequestDto;
import com.tekpyramid.tourmanagementcrud.tourpackage.dto.packageresponsedto.PackageResponseDto;
import com.tekpyramid.tourmanagementcrud.tourpackage.service.TourPackageService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import static io.lettuce.core.GeoArgs.Sort.desc;

@RestController
@AllArgsConstructor
@Slf4j
@RequestMapping("/tourpackage")
public class TourPackageController {

    private final TourPackageService tourPackageService;


    @PostMapping("/addPackage")
    public ResponseEntity<CommonResponse> addPackage(@Valid @RequestBody PackageRequestDto packageRequestDto) {

        log.info("API: Add addPackage  called");

        return ResponseEntity.status(HttpStatus.CREATED).body(new CommonResponse(false,
                "Package inserted successfully",
                tourPackageService.addPackage(packageRequestDto)));
    }


    @GetMapping("/allPackages")
    public ResponseEntity<CommonResponse> getAllPackages(@RequestParam(defaultValue = "id") String sort,
                                                         @RequestParam(defaultValue = "false") boolean desc,
                                                         @RequestParam(defaultValue = "1") int page,
                                                         @RequestParam(defaultValue = "10") int size) {
        log.info("API: Get allPackages called");

        return ResponseEntity.status(HttpStatus.OK).body(new CommonResponse(false,
                "All Packages Are fetched Successfully",
                tourPackageService.getAllPackages(sort,desc,page,size)));
    }

    /*@PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/tourPackageUpdate/{id}")
    public ResponseEntity<CommonResponse> updateUser(@PathVariable String email,
                                                     @RequestParam(required = false) String name,
                                                     @RequestParam(required = false) String phoneNumber,
                                                     @RequestParam(required = false) String password) {

        log.info("API: Update User called");

        return ResponseEntity.status(HttpStatus.OK)
                .body(new CommonResponse(false, "Update Successfully",
                        userService.updateUsers(email, name, phoneNumber, password)));

*/


    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("tourPackageDelete/{id}")
    public ResponseEntity<CommonResponse> deletePackage(@PathVariable Long id) {

        log.info("API: Delete API called");

        return ResponseEntity.status(HttpStatus.OK)
                        .body(new CommonResponse(false,
                "Package deleted successfully", tourPackageService.deletePackage(id)));
    }


}
