package com.exemple.jefendikoo.services.Impl;

import com.exemple.jefendikoo.services.FileStorageService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Instant;
import java.util.stream.Stream;
import jakarta.annotation.PostConstruct;

@Service
public class FileStorageServiceImpl implements FileStorageService {

    @Value("${file.upload-dir:uploads}")
    private String uploadDir;

    private Path rootLocation;

    @PostConstruct
    public void onStartup() {
        init();
    }

    @Override
    public void init() {
        try {
            rootLocation = Paths.get(uploadDir);
            Files.createDirectories(rootLocation);
        } catch (IOException e) {
            throw new RuntimeException("Could not initialize storage", e);
        }
    }

    @Override
    public String save(MultipartFile file, String fileName) {
        try {
            if (file.isEmpty()) {
                throw new RuntimeException("Failed to store empty file " + fileName);
            }
            
            if (rootLocation == null) {
                init();
            }
            
            // Déterminer un nom de fichier
            String original = file.getOriginalFilename() != null ? file.getOriginalFilename() : "file";
            String baseName = (fileName != null && !fileName.isBlank()) ? fileName : original;
            // Normaliser + suffixe unique pour éviter les collisions
            String normalizedFileName = baseName.replaceAll("[^a-zA-Z0-9._-]", "_");
            int dot = normalizedFileName.lastIndexOf('.');
            String name = dot > 0 ? normalizedFileName.substring(0, dot) : normalizedFileName;
            String ext = dot > 0 ? normalizedFileName.substring(dot) : "";
            normalizedFileName = name + "_" + Instant.now().toEpochMilli() + ext;
            Path targetLocation = rootLocation.resolve(normalizedFileName);
            
            Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);
            
            return normalizedFileName;
        } catch (IOException e) {
            throw new RuntimeException("Failed to store file " + fileName, e);
        }
    }

    @Override
    public Resource load(String filename) {
        try {
            if (rootLocation == null) {
                init();
            }
            
            Path file = rootLocation.resolve(filename);
            Resource resource = new UrlResource(file.toUri());
            
            if (resource.exists() || resource.isReadable()) {
                return resource;
            } else {
                throw new RuntimeException("Could not read file: " + filename);
            }
        } catch (MalformedURLException e) {
            throw new RuntimeException("Could not read file: " + filename, e);
        }
    }

    @Override
    public void deleteAll() {
        try {
            if (rootLocation != null && Files.exists(rootLocation)) {
                Files.walk(rootLocation)
                    .sorted((a, b) -> b.compareTo(a))
                    .forEach(path -> {
                        try {
                            Files.delete(path);
                        } catch (IOException e) {
                            // Log the error but continue
                        }
                    });
            }
        } catch (IOException e) {
            throw new RuntimeException("Could not delete files", e);
        }
    }

    @Override
    public Stream<Path> loadAll() {
        try {
            if (rootLocation == null) {
                init();
            }
            
            return Files.walk(rootLocation, 1)
                .filter(path -> !path.equals(rootLocation))
                .map(rootLocation::relativize);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read stored files", e);
        }
    }
}
