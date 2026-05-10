package com.veterinaria.ohmydog.domain.service;

import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.Resource;

import java.io.IOException;

public interface IFileSystemStorageService {
    void init() throws IOException;
    String store(MultipartFile file);
    Resource loadAsResource (String filename);
}
