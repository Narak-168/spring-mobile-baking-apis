package kh.edu.istad.mobileapi.controller;

import kh.edu.istad.mobileapi.dto.MediaResponse;
import kh.edu.istad.mobileapi.service.MediaService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;


@RestController
@RequestMapping("/api/v1/medias")
@RequiredArgsConstructor
public class MediaController {

    private final MediaService mediaService;

    @PostMapping
    public MediaResponse upload(@RequestBody MultipartFile file) {
        return mediaService.upload(file);
    }
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/files")
    public List<MediaResponse> uploadMultiple(@RequestBody List<MultipartFile> files) {
        return mediaService.uploadMultiple(files);
    }

    @GetMapping("/download/{fileName}")
    public ResponseEntity<Resource> download(@PathVariable String fileName){
        return mediaService.downloadFileByName(fileName);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{fileName}")
    public void deleteFile(@PathVariable String fileName){
        mediaService.deleteFileByName(fileName);
    }
}