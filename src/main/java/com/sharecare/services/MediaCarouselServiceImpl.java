package com.sharecare.services;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sharecare.dto.MediaCarouselDTO;
import com.sharecare.entity.MediaCarousel;
import com.sharecare.repository.MediaCarouselRepository;

@Service
public class MediaCarouselServiceImpl implements MediaCarouselService {

    @Autowired
    private MediaCarouselRepository mediaRepository;

    private static final Pattern VIDEO_PATTERN = Pattern.compile(".*\\.(mp4|avi|mov|wmv|flv|mkv|webm|ogg|m4v)$", Pattern.CASE_INSENSITIVE);

    @Override
    public MediaCarouselDTO createMedia(MediaCarouselDTO mediaDTO) {
        MediaCarousel media = new MediaCarousel();
        String mediaData = mediaDTO.getMediaUrlOrImage();

        if (isBase64(mediaData)) {
            byte[] decodedImage = Base64.getDecoder().decode(mediaData);
            media.setMediaUrlOrImage(Base64.getEncoder().encodeToString(decodedImage)); // Store encoded image
        } else if (isVideoUrl(mediaData)) {
            media.setMediaUrlOrImage(mediaData); // Store video URL directly
        } else {
            media.setMediaUrlOrImage(mediaData); // Store normal image URL
        }

        media = mediaRepository.save(media);
        return new MediaCarouselDTO(media.getCarouselId().toHexString(), media.getMediaUrlOrImage());
    }

    @Override
    public Iterable<MediaCarouselDTO> getAllMedia() {
        List<MediaCarouselDTO> mediaDTOs = new ArrayList<>();
        for (MediaCarousel media : mediaRepository.findAll()) {
            mediaDTOs.add(new MediaCarouselDTO(media.getCarouselId().toHexString(), media.getMediaUrlOrImage()));
        }
        return mediaDTOs;
    }

    @Override
    public Optional<MediaCarouselDTO> getMediaById(String carouselId) {
        return mediaRepository.findById(new ObjectId(carouselId)).map(media -> 
            new MediaCarouselDTO(media.getCarouselId().toHexString(), media.getMediaUrlOrImage())
        );
    }

    @Override
    public Optional<MediaCarouselDTO> updateMedia(String carouselId, MediaCarouselDTO mediaDTO) {
        return mediaRepository.findById(new ObjectId(carouselId)).map(media -> {
            String mediaData = mediaDTO.getMediaUrlOrImage();

            if (isBase64(mediaData)) {
                byte[] decodedImage = Base64.getDecoder().decode(mediaData);
                media.setMediaUrlOrImage(Base64.getEncoder().encodeToString(decodedImage));
            } else if (isVideoUrl(mediaData)) {
                media.setMediaUrlOrImage(mediaData);
            } else {
                media.setMediaUrlOrImage(mediaData);
            }

            MediaCarousel updatedMedia = mediaRepository.save(media);
            return Optional.of(new MediaCarouselDTO(updatedMedia.getCarouselId().toHexString(), updatedMedia.getMediaUrlOrImage()));
        }).orElse(Optional.empty());
    }

    @Override
    public String deleteMedia(String carouselId) {
        if (mediaRepository.existsById(new ObjectId(carouselId))) {
            mediaRepository.deleteById(new ObjectId(carouselId));
            return "Delete successful";
        }
        return "Data not found";
    }

    public  boolean isBase64(String data) {
        if (data == null || data.isEmpty()) {
            return false;
        }
        return !data.startsWith("http") && data.matches("^[A-Za-z0-9+/]+={0,2}$");
    }

    public boolean isVideoUrl(String url) {
        return url != null && VIDEO_PATTERN.matcher(url).matches();
    }
}