package com.crio.RentVideo.repository;
import com.crio.RentVideo.model.Rental;
import com.crio.RentVideo.model.User;
import com.crio.RentVideo.model.Video;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface RentalRepository extends JpaRepository<Rental, Long> {
    List<Rental> findByUserAndReturnedFalse(User user);
    List<Rental> findByVideoAndReturnedFalse(Video video);
}
