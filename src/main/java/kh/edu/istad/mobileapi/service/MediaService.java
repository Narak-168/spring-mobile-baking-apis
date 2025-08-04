package kh.edu.istad.mobileapi.service;

import kh.edu.istad.mobileapi.dto.MediaResponse;
import org.springframework.web.multipart.MultipartFile;

public interface MediaService {
    /**
     * Upload single file
     * @param file from HTTP requestion
     * @return MediaResponse
     */
    MediaResponse upload(MultipartFile file);
}
