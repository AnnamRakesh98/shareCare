package com.sharecare.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MediaCarouselDTO {
    private String carouselId;
    private String mediaUrlOrImage;  // Base64 image or video URL
}