package com.tekpyramid.tourmanagementcrud.booking.service.bookingserviceimpl;

import com.tekpyramid.tourmanagementcrud.booking.dto.bookingrequestdto.BookingRequestDto;
import com.tekpyramid.tourmanagementcrud.booking.dto.bookingresponsedto.BookingResponseDto;
import com.tekpyramid.tourmanagementcrud.booking.entity.Booking;
import com.tekpyramid.tourmanagementcrud.booking.repository.BookingRepository;
import com.tekpyramid.tourmanagementcrud.booking.service.BookingService;
import com.tekpyramid.tourmanagementcrud.common.exception.UserNotFoundException;
import com.tekpyramid.tourmanagementcrud.tourpackage.entity.TourPackage;
import com.tekpyramid.tourmanagementcrud.tourpackage.repository.TourPackageRepository;
import com.tekpyramid.tourmanagementcrud.user.entity.User;
import com.tekpyramid.tourmanagementcrud.user.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Slf4j
@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository repository;
    private final TourPackageRepository tourPackageRepository;
    private final UserRepository userRepository;

    @Override
    public BookingResponseDto addBooking(BookingRequestDto bookingRequestDto,
                                         Authentication authentication) {

        log.info("Service: Creating booking");

        //  1. Get logged-in username
        String username = authentication.getName();

        //  2. Fetch user from DB
        User user = userRepository.findByEmail(username)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        //  3. Fetch package
        TourPackage pkg = tourPackageRepository.findById(bookingRequestDto.getPackageId())
                .orElseThrow(() -> new RuntimeException("Package not found"));

        //  4. Calculate price
        double pricePerPerson = pkg.getPrice();
        double totalAmount = pricePerPerson * bookingRequestDto.getNumberOfPersons();

        //  5. Create booking
        Booking booking = Booking.builder()
                .user(user)
                .tourPackage(pkg)
                .numberOfPersons(bookingRequestDto.getNumberOfPersons())
                .pricePerPerson(pricePerPerson)
                .totalAmount(totalAmount)
                .travelDate(bookingRequestDto.getTravelDate())
                .specialRequests(bookingRequestDto.getSpecialRequests())
                .build();

        Booking saved = repository.save(booking);

        return mapToResponse(saved);
    }

    //  Mapping Method
    private BookingResponseDto mapToResponse(Booking booking) {

        return BookingResponseDto.builder()
                .id(booking.getId())
                .userName(booking.getUser().getName())
                .packageName(booking.getTourPackage().getName())
                .numberOfPersons(booking.getNumberOfPersons())
                .pricePerPerson(booking.getPricePerPerson())
                .totalAmount(booking.getTotalAmount())
                .bookingDate(booking.getBookingDate())
                .travelDate(booking.getTravelDate())
                .status(booking.getStatus())
                .paymentStatus(booking.getPaymentStatus())
                .paymentId(booking.getPaymentId())
                .specialRequests(booking.getSpecialRequests())
                .build();
    }
}