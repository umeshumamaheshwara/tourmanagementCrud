package com.tekpyramid.tourmanagementcrud.user.service.userServiceImpl;

import com.tekpyramid.tourmanagementcrud.common.constants.Role;
import com.tekpyramid.tourmanagementcrud.common.constants.Status;
import com.tekpyramid.tourmanagementcrud.common.exception.UserNotFoundException;
import com.tekpyramid.tourmanagementcrud.config.security.JwtUtil;
import com.tekpyramid.tourmanagementcrud.user.dto.authRequestDto.LoginRequestDto;
import com.tekpyramid.tourmanagementcrud.user.dto.userRequestDto.UserRequestDto;
import com.tekpyramid.tourmanagementcrud.user.dto.userResponseDto.LoginResponseDto;
import com.tekpyramid.tourmanagementcrud.user.dto.userResponseDto.UserResponseDto;
import com.tekpyramid.tourmanagementcrud.user.entity.User;
import com.tekpyramid.tourmanagementcrud.user.repository.UserRepository;
import com.tekpyramid.tourmanagementcrud.user.service.UserNotificationService.NotificationService;
import com.tekpyramid.tourmanagementcrud.user.service.UserService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.data.domain.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final NotificationService notificationService;


    @Override
    @CacheEvict(value = "usersList", allEntries = true)
    public UserResponseDto addUser(UserRequestDto userRequestDto) {

        log.info("Service: Creating user with email: {}", userRequestDto.getEmail());

        User user = new User();

        user.setName(userRequestDto.getName());
        user.setEmail(userRequestDto.getEmail());
        user.setPassword(passwordEncoder.encode(userRequestDto.getPassword()));
        user.setPhoneNumber(userRequestDto.getPhoneNumber());

        // Role logic
        if (repository.count() == 0) {
            user.setRole(Role.ADMIN);


        } else {
            user.setRole(Role.USER);
        }

        user.setStatus(Status.ACTIVE);

        User savedUser = repository.save(user);

        log.info("User created successfully, email={}", savedUser.getEmail());

        notificationService.sendNotification("User Created: " + savedUser.getEmail());

        UserResponseDto userResponseDto = new UserResponseDto();
        BeanUtils.copyProperties(savedUser, userResponseDto);

        return userResponseDto;
    }


    @Override
    @Cacheable(value = "users", key = "#sort + ':' + #desc + ':' + #page + ':' + #size")
    public List<UserResponseDto> fetch(String sort, boolean desc, int page, int size) {

        Sort sorting = desc ? Sort.by(sort).descending() : Sort.by(sort).ascending();

        Pageable pageable = PageRequest.of(page - 1, size, sorting);

        Page<User> userPage = repository.findAll(pageable);

        log.info("Fetched {} users from DB", userPage.getTotalElements());


        return userPage.getContent()
                .stream()
                .map(user -> {
                    UserResponseDto dto = new UserResponseDto();
                    BeanUtils.copyProperties(user, dto);
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Override
    @CacheEvict(value = "users", allEntries = true)
    public UserResponseDto delete(long id) {

        log.warn("Service: Deleting user with id: {}", id);

       /* User user = repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User Id not found"));*/

        User user = repository.findById(id)
                .orElseThrow(() -> {
                    log.error("Delete failed - User not found with id: {}", id);
                    return new UserNotFoundException("User Id not found");
                });

        repository.deleteById(id);

        log.warn("User deleted | id={}, email={}", id, user.getEmail());

        notificationService.sendNotification("User Deleted: " + user.getEmail());

        UserResponseDto deletedUser = new UserResponseDto();
        BeanUtils.copyProperties(user, deletedUser);

        return deletedUser;
    }

    @Override
    @Transactional
    @Caching(put = { @CachePut(value = "users", key = "#email") },
            evict = { @CacheEvict(value = "users", allEntries = true) })
    public UserResponseDto updateUsers(String email, String name, String phoneNumber, String password) {

       /* User user = repository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found with email: " + email));*/


        User user = repository.findByEmail(email)
                .orElseThrow(() -> {
                    log.error("Update failed - User not found with email: {}", email);
                    return new UserNotFoundException("User not found with email: " + email);
                });

        if (name != null) {
            user.setName(name);
        }

        if (phoneNumber != null) {
            user.setPhoneNumber(phoneNumber);
        }

        if (password != null) {
            user.setPassword(passwordEncoder.encode(password));
        }

        // No repository.save() needed because of Dirty Checking

        log.info("User updated successfully | email={}", email);

        notificationService.sendNotification("User Updated: " + user.getEmail());

        UserResponseDto responseDto = new UserResponseDto();
        BeanUtils.copyProperties(user, responseDto);

        return responseDto;
    }


    @Override
    public LoginResponseDto login(LoginRequestDto loginRequest) {

        /*User user = repository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new UserNotFoundException("Invalid email or password"));

*/
        User user = repository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> {
                    log.error("Login failed - Invalid email: {}", loginRequest.getEmail());
                    return new UserNotFoundException("Invalid email or password");
                });

        boolean passwordMatches =
                passwordEncoder.matches(loginRequest.getPassword(), user.getPassword());

       /* if (!passwordMatches) {
            throw new UserNotFoundException("Invalid email or password");
        }*/

        if (!passwordMatches) {
            log.error("Login failed - Invalid password for email: {}", loginRequest.getEmail());
            throw new UserNotFoundException("Invalid email or password");
        }


        String token = JwtUtil.generateToken(user);

        log.info("User logged in successfully | email={}", user.getEmail());

        return new LoginResponseDto(
                token,
                user.getEmail(),
                user.getRole().name()
        );
    }
}