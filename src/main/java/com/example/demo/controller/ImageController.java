package com.example.demo.controller;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.UUID;

@RestController
@RequestMapping("/api/images")
@CrossOrigin
public class ImageController {

    @Value("${file.upload-dir}")
    private String uploadDir;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/upload")
    public String uploadImage(@RequestParam("file") MultipartFile file) throws IOException {

        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();

        String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
        File dest = new File(dir, filename);

        file.transferTo(dest);

        return "http://localhost:8080/api/images/" + filename;
    }

    @GetMapping("/{filename}")
    public byte[] getImage(@PathVariable String filename) throws IOException {
        File file = new File(uploadDir + "/" + filename);
        return Files.readAllBytes(file.toPath());
    }
}
