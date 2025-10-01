package com.crio.RentVideo.service;
import com.crio.RentVideo.exception.MaxRentalLimitException;
import com.crio.RentVideo.exception.ResourceNotFoundException;
import com.crio.RentVideo.model.Rental;
import com.crio.RentVideo.model.User;
import com.crio.RentVideo.model.Video;
import com.crio.RentVideo.repository.RentalRepository;
import com.crio.RentVideo.repository.UserRepository;
import com.crio.RentVideo.repository.VideoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class RentalService {
    @Autowired
    private RentalRepository rentalRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private VideoRepository videoRepository;

    public Rental rentVideo(Long userId, Long videoId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Video video = videoRepository.findById(videoId)
                .orElseThrow(() -> new ResourceNotFoundException("Video not found"));

        if (!video.isAvailable()) {
            throw new RuntimeException("Video not available");
        }

        List<Rental> activeRentals = rentalRepository.findByUserAndReturnedFalse(user);
        if (activeRentals.size() >= 2) {
            throw new MaxRentalLimitException("Max 2 active rentals allowed");
        }

        video.setAvailable(false);
        videoRepository.save(video);

        Rental rental = new Rental();
        rental.setUser(user);
        rental.setVideo(video);
        return rentalRepository.save(rental);
    }

    public Rental returnVideo(Long userId, Long videoId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Video video = videoRepository.findById(videoId)
                .orElseThrow(() -> new ResourceNotFoundException("Video not found"));

        Rental rental = rentalRepository.findByUserAndReturnedFalse(user).stream()
                .filter(r -> r.getVideo().getId().equals(videoId))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Active rental not found"));

        rental.setReturned(true);
        video.setAvailable(true);
        videoRepository.save(video);
        return rentalRepository.save(rental);
    }
}
