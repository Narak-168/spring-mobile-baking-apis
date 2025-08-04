package kh.edu.istad.mobileapi.service;

import kh.edu.istad.mobileapi.dto.MediaResponse;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface MediaService {
    /**
     * Upload single file
     * @param file from HTTP requestion
     * @return MediaResponse
     */
    MediaResponse upload(MultipartFile file);

    //Upload multiple files
    List<MediaResponse> uploadMultiple(List<MultipartFile> files);

    //Download a file by name
    ResponseEntity<Resource> downloadFileByName(String fileName);

    //Delete a file by name
    void deleteFileByName(String name);
}
