package com.crio.RentVideo.service;

import com.crio.RentVideo.exception.ResourceNotFoundException;
import com.crio.RentVideo.model.Video;
import com.crio.RentVideo.repository.VideoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class VideoService {

    @Autowired
    private VideoRepository videoRepository;

    public List<Video> getAllAvailableVideos() {
        return videoRepository.findByAvailableTrue();
    }

    public Video createVideo(Video video) {
        return videoRepository.save(video);
    }

    public Video updateVideo(Long id, Video updatedVideo) {
        Video video = videoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Video not found"));
        video.setTitle(updatedVideo.getTitle());
        video.setDirector(updatedVideo.getDirector());
        video.setGenre(updatedVideo.getGenre());
        video.setAvailable(updatedVideo.isAvailable());
        return videoRepository.save(video);
    }

    public void deleteVideo(Long id) {
        Video video = videoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Video not found"));
        videoRepository.delete(video);
    }
}
