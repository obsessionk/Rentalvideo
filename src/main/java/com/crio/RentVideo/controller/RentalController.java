package com.crio.RentVideo.controller;

import com.crio.RentVideo.model.Rental;
import com.crio.RentVideo.service.RentalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rentals")
public class RentalController {

    @Autowired
    private RentalService rentalService;

    @PostMapping("/rent/{videoId}")
    public ResponseEntity<Rental> rentVideo(@AuthenticationPrincipal Long userId,
                                            @PathVariable Long videoId) {
        Rental rental = rentalService.rentVideo(userId, videoId);
        return ResponseEntity.ok(rental);
    }

    @PostMapping("/return/{videoId}")
    public ResponseEntity<Rental> returnVideo(@AuthenticationPrincipal Long userId,
                                              @PathVariable Long videoId) {
        Rental rental = rentalService.returnVideo(userId, videoId);
        return ResponseEntity.ok(rental);
    }
}
