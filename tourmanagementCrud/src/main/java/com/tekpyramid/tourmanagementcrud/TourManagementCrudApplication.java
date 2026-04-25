package com.tekpyramid.tourmanagementcrud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EnableCaching

@EnableJpaRepositories(basePackages = {
		"com.tekpyramid.tourmanagementcrud.tourpackage.repository",
		"com.tekpyramid.tourmanagementcrud.user.repository",
		"com.tekpyramid.tourmanagementcrud.booking.repository",
		"com.tekpyramid.tourmanagementcrud.payment.repository",
		"com.tekpyramid.tourmanagementcrud.notification.repository"
})
@EnableMongoRepositories(basePackages = {"com.tekpyramid.tourmanagementcrud.place.repository"})

public class TourManagementCrudApplication {

	public static void main(String[] args) {
		SpringApplication.run(TourManagementCrudApplication.class, args);
	}

}
