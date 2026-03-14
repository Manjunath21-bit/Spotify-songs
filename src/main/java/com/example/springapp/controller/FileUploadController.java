package com.example.springapp.controller;

import com.example.springapp.dto.UploadResponse;
import com.example.springapp.model.Song;
import com.example.springapp.service.SongService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.MediaType;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@RestController
@RequestMapping("/api/files")
@CrossOrigin(origins = "*")
public class FileUploadController {

    private static final String UPLOAD_DIR = "uploads/audio/";
    private static final String IMAGE_UPLOAD_DIR = "uploads/images/";
    private final SongService songService;

    public FileUploadController(SongService songService) {
        this.songService = songService;
    }

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<UploadResponse> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            // Create upload directory if it doesn't exist
            Path uploadPath = Paths.get(UPLOAD_DIR);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // Validate file type
            String contentType = file.getContentType();
            if (contentType == null || !contentType.startsWith("audio/")) {
                UploadResponse response = new UploadResponse("Only audio files are allowed");
                return ResponseEntity.badRequest().body(response);
            }

            // Generate unique filename
            String originalFilename = file.getOriginalFilename();
            String extension = originalFilename != null ? 
                originalFilename.substring(originalFilename.lastIndexOf(".")) : ".mp3";
            String filename = UUID.randomUUID().toString() + extension;

            // Save file
            Path filePath = uploadPath.resolve(filename);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            // Return file URL
            String fileUrl = "/api/files/audio/" + filename;
            UploadResponse response = new UploadResponse(filename, fileUrl, "File uploaded successfully");

            return ResponseEntity.ok(response);

        } catch (IOException e) {
            e.printStackTrace();
            UploadResponse response = new UploadResponse("Failed to upload file: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping(value = "/upload-and-create", consumes = MediaType.MULTIPART_FORM_DATA_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Song> uploadAndCreate(
            @RequestParam("file") MultipartFile file,
            @RequestParam("title") String title,
            @RequestParam("duration") String duration,
            @RequestParam("genre") String genre,
            @RequestParam(value = "year", required = false) Integer year,
            @RequestParam(value = "image", required = false) String image
    ) {
        try {
            Path uploadPath = Paths.get(UPLOAD_DIR);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            String contentType = file.getContentType();
            if (contentType == null || !contentType.startsWith("audio/")) {
                return ResponseEntity.badRequest().build();
            }

            String originalFilename = file.getOriginalFilename();
            String extension = originalFilename != null ?
                originalFilename.substring(originalFilename.lastIndexOf(".")) : ".mp3";
            String filename = UUID.randomUUID().toString() + extension;

            Path filePath = uploadPath.resolve(filename);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            String fileUrl = "/api/files/audio/" + filename;

            Song song = new Song();
            song.setTitle(title);
            song.setDuration(duration);
            song.setGenre(genre);
            song.setFileUrl(fileUrl);
            if (year != null) song.setYear(year);
            if (image != null && !image.isBlank()) song.setImage(image);

            Song saved = songService.createSong(song);
            return ResponseEntity.ok(saved);
        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/audio/{filename}")
    public ResponseEntity<Resource> getAudioFile(
            @PathVariable String filename,
            @RequestHeader(value = "Range", required = false) String rangeHeader
    ) {
        try {
            Path filePath = Paths.get(UPLOAD_DIR + filename);

            if (!Files.exists(filePath)) {
                return ResponseEntity.notFound().build();
            }

            long fileSize = Files.size(filePath);
            String contentType = getContentType(filename);

            // Always advertise range support
            HttpHeaders headers = new HttpHeaders();
            headers.add("Accept-Ranges", "bytes");
            headers.add("Content-Type", contentType);

            // If no Range header, return full file
            if (rangeHeader == null || !rangeHeader.startsWith("bytes=")) {
                byte[] allBytes = Files.readAllBytes(filePath);
                headers.setContentLength(allBytes.length);
                return ResponseEntity.ok()
                        .headers(headers)
                        .body(new ByteArrayResource(allBytes));
            }

            // Parse simple single range: bytes=start-end
            String rangeValue = rangeHeader.replace("bytes=", "").trim();
            String[] parts = rangeValue.split("-");

            long start;
            long end;

            try {
                start = parts[0].isEmpty() ? 0 : Long.parseLong(parts[0]);
                end = (parts.length > 1 && !parts[1].isEmpty()) ? Long.parseLong(parts[1]) : fileSize - 1;
            } catch (NumberFormatException ex) {
                start = 0;
                end = fileSize - 1;
            }

            if (start < 0) start = 0;
            if (end >= fileSize) end = fileSize - 1;
            if (start > end) start = 0;

            int contentLength = (int) ((end - start) + 1);
            byte[] data = new byte[contentLength];

            try (RandomAccessFile raf = new RandomAccessFile(filePath.toFile(), "r")) {
                raf.seek(start);
                raf.readFully(data);
            }

            headers.add("Content-Range", String.format("bytes %d-%d/%d", start, end, fileSize));
            headers.setContentLength(contentLength);

            return ResponseEntity.status(HttpStatus.PARTIAL_CONTENT)
                    .headers(headers)
                    .body(new ByteArrayResource(data));

        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/audio/{filename}")
    public ResponseEntity<UploadResponse> deleteAudioFile(@PathVariable String filename) {
        try {
            Path filePath = Paths.get(UPLOAD_DIR + filename);
            
            if (!Files.exists(filePath)) {
                UploadResponse response = new UploadResponse("File not found");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }

            Files.delete(filePath);
            UploadResponse response = new UploadResponse(filename, null, "File deleted successfully");
            return ResponseEntity.ok(response);

        } catch (IOException e) {
            UploadResponse response = new UploadResponse("Failed to delete file: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping(value = "/upload-image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<UploadResponse> uploadImage(@RequestParam("file") MultipartFile file) {
        try {
            // Create upload directory if it doesn't exist
            Path uploadPath = Paths.get(IMAGE_UPLOAD_DIR);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // Validate file type
            String contentType = file.getContentType();
            if (contentType == null || !contentType.startsWith("image/")) {
                UploadResponse response = new UploadResponse("Only image files are allowed");
                return ResponseEntity.badRequest().body(response);
            }

            // Generate unique filename
            String originalFilename = file.getOriginalFilename();
            String extension = originalFilename != null ? 
                originalFilename.substring(originalFilename.lastIndexOf(".")) : ".jpg";
            String filename = UUID.randomUUID().toString() + extension;

            // Save file
            Path filePath = uploadPath.resolve(filename);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            // Return file URL
            String fileUrl = "/api/files/image/" + filename;
            UploadResponse response = new UploadResponse(filename, fileUrl, "Image uploaded successfully");

            return ResponseEntity.ok(response);

        } catch (IOException e) {
            e.printStackTrace();
            UploadResponse response = new UploadResponse("Failed to upload image: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/image/{filename}")
    public ResponseEntity<Resource> getImageFile(@PathVariable String filename) {
        try {
            Path filePath = Paths.get(IMAGE_UPLOAD_DIR + filename);

            if (!Files.exists(filePath)) {
                return ResponseEntity.notFound().build();
            }

            byte[] fileBytes = Files.readAllBytes(filePath);
            String contentType = getImageContentType(filename);

            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .body(new ByteArrayResource(fileBytes));

        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/image/{filename}")
    public ResponseEntity<UploadResponse> deleteImageFile(@PathVariable String filename) {
        try {
            Path filePath = Paths.get(IMAGE_UPLOAD_DIR + filename);
            
            if (!Files.exists(filePath)) {
                UploadResponse response = new UploadResponse("Image not found");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }

            Files.delete(filePath);
            UploadResponse response = new UploadResponse(filename, null, "Image deleted successfully");
            return ResponseEntity.ok(response);

        } catch (IOException e) {
            UploadResponse response = new UploadResponse("Failed to delete image: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    private String getContentType(String filename) {
        String extension = filename.toLowerCase();
        if (extension.endsWith(".mp3")) return "audio/mpeg";
        if (extension.endsWith(".wav")) return "audio/wav";
        if (extension.endsWith(".ogg")) return "audio/ogg";
        if (extension.endsWith(".m4a")) return "audio/mp4";
        if (extension.endsWith(".flac")) return "audio/flac";
        return "audio/mpeg"; // default
    }

    private String getImageContentType(String filename) {
        String extension = filename.toLowerCase();
        if (extension.endsWith(".jpg") || extension.endsWith(".jpeg")) return "image/jpeg";
        if (extension.endsWith(".png")) return "image/png";
        if (extension.endsWith(".gif")) return "image/gif";
        if (extension.endsWith(".webp")) return "image/webp";
        if (extension.endsWith(".svg")) return "image/svg+xml";
        return "image/jpeg"; // default
    }
}
