package com.crio.RentVideo.repository;
import com.crio.RentVideo.model.Video;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface VideoRepository extends JpaRepository<Video, Long> {
    List<Video> findByAvailableTrue();
}
