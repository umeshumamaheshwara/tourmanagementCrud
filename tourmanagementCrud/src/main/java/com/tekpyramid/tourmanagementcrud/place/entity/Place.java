package com.tekpyramid.tourmanagementcrud.place.entity;


import com.tekpyramid.tourmanagementcrud.common.audit.Auditable;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "places")
public class Place extends Auditable {

    @Id
    private String id;

    private String name;
    private String location;
    private Double price;
    private String description;


    private byte[] image;

    private String contentType; // image/jpeg, image/png

}