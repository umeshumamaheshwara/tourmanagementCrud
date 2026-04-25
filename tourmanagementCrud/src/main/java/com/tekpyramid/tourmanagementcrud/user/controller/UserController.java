package com.tekpyramid.tourmanagementcrud.user.controller;

import com.tekpyramid.tourmanagementcrud.common.commonResponse.CommonResponse;
import com.tekpyramid.tourmanagementcrud.user.dto.userRequestDto.UserRequestDto;
import com.tekpyramid.tourmanagementcrud.user.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@Slf4j
@AllArgsConstructor
@RequestMapping("/user")
public class UserController {

    private final UserService userService;


    @PostMapping("/add")
    public ResponseEntity<CommonResponse> addusers(@Valid @RequestBody UserRequestDto userRequestDto) {

        log.info("API: Add User called");

        return ResponseEntity.status(HttpStatus.CREATED).body(new CommonResponse(false,
                        "User inserted successfully",
                        userService.addUser(userRequestDto)));
    }

    @GetMapping("/getAllUsers")
    public ResponseEntity<CommonResponse> getAllUser(@RequestParam(defaultValue = "id") String sort,
                                                     @RequestParam(defaultValue = "false") boolean desc,
                                                     @RequestParam(defaultValue = "1") int page,
                                                     @RequestParam(defaultValue = "10") int size) {

        log.info("API: Get All Users called");

        return ResponseEntity.status(HttpStatus.OK).body(new CommonResponse(false, "Successfully Fetched",
                        userService.fetch(sort, desc, page, size)));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<CommonResponse> deleteUser(@PathVariable("id") long id) {

        log.info("API: Delete User called");

        return ResponseEntity.status(HttpStatus.OK)
                .body(new CommonResponse(false, "Delete Successfully",
                        userService.delete(id)));

    }

    @PatchMapping("/update/{email}")
    public ResponseEntity<CommonResponse> updateUser(@PathVariable String email,
                @RequestParam(required = false) String name,
                @RequestParam(required = false) String phoneNumber,
                @RequestParam(required = false) String password) {

        log.info("API: Update User called");

        return ResponseEntity.status(HttpStatus.OK)
                .body(new CommonResponse(false, "Update Successfully",
                        userService.updateUsers(email, name, phoneNumber, password)));


    }
}

