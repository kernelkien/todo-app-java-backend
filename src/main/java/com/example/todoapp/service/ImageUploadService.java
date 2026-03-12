package com.example.todoapp.service;

import net.coobird.thumbnailator.Thumbnails;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.Map;
import java.util.UUID;

@Service
public class ImageUploadService {

    private final Path uploadRoot = Paths.get(
            System.getProperty("user.dir"), "uploads"
    );

    public Map<String, String> uploadImage(MultipartFile file) throws IOException {

        if (file.isEmpty()) {
            throw new IllegalArgumentException("File is empty");
        }

        String originalName = file.getOriginalFilename();

        String ext = (originalName != null && originalName.contains("."))
                ? originalName.substring(originalName.lastIndexOf(".") + 1).toLowerCase()
                : "jpg";

        if (!ext.matches("jpg|jpeg|png|gif")) {
            throw new IllegalArgumentException("Invalid file type");
        }

        String fileName = UUID.randomUUID().toString();

        Path originalsDir = uploadRoot.resolve("originals");
        Path thumbnailsDir = uploadRoot.resolve("thumbnails");

        Path originalPath = originalsDir.resolve(fileName + "." + ext);
        Path thumbnailPath = thumbnailsDir.resolve(fileName + "." + ext);

        Files.write(originalPath, file.getBytes());

        Thumbnails.of(originalPath.toFile())
                .size(200, 200)
                .keepAspectRatio(true)
                .toFile(thumbnailPath.toFile());

        return Map.of(
                "imageUrl", "/uploads/originals/" + fileName + "." + ext,
                "thumbUrl", "/uploads/thumbnails/" + fileName + "." + ext
        );
    }
}