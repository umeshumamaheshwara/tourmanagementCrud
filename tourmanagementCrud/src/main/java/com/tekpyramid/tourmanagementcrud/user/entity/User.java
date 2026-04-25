package com.tekpyramid.tourmanagementcrud.user.entity;

import com.tekpyramid.tourmanagementcrud.common.audit.Auditable;
import com.tekpyramid.tourmanagementcrud.common.constants.Role;
import com.tekpyramid.tourmanagementcrud.common.constants.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User extends Auditable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(unique = true, nullable = false)
    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    private Role role;  // enum

    @Enumerated(EnumType.STRING)
    private Status status; // enum


}
