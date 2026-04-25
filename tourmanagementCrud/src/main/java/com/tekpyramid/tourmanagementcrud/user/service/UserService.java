package com.tekpyramid.tourmanagementcrud.user.service;

import com.tekpyramid.tourmanagementcrud.user.dto.authRequestDto.LoginRequestDto;
import com.tekpyramid.tourmanagementcrud.user.dto.userRequestDto.UserRequestDto;
import com.tekpyramid.tourmanagementcrud.user.dto.userResponseDto.LoginResponseDto;
import com.tekpyramid.tourmanagementcrud.user.dto.userResponseDto.UserResponseDto;
import jakarta.validation.Valid;

import java.util.List;

public interface UserService {

    UserResponseDto addUser(@Valid UserRequestDto userRequestDto);

    List<UserResponseDto> fetch(String sort, boolean desc, int page, int size);


    UserResponseDto delete(long id);

    UserResponseDto updateUsers(@Valid String email, String name, String phoneNumber, String password);


    LoginResponseDto login(LoginRequestDto loginRequest);
}
