package com.veterinaria.ohmydog.controller;

import com.veterinaria.ohmydog.domain.service.FileSystemStorageService;
import com.veterinaria.ohmydog.domain.service.IFileSystemStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.nio.file.Files;

@RestController
@RequestMapping("/media")
public class MediaController {
    @Autowired
    private IFileSystemStorageService storageService;


    @GetMapping("/{filename:.+}")
    public ResponseEntity<Resource> getFile (@PathVariable String filename) throws IOException {
        Resource file = storageService.loadAsResource(filename);
        String contentType = Files.probeContentType(file.getFile().toPath());

        return ResponseEntity
                .ok()
                .header(HttpHeaders.CONTENT_TYPE, contentType)
                .body(file);
    }

}
