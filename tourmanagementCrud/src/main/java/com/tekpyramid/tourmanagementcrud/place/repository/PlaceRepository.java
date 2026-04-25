package com.tekpyramid.tourmanagementcrud.place.repository;

import com.tekpyramid.tourmanagementcrud.place.entity.Place;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PlaceRepository extends MongoRepository<Place,String> {


}
