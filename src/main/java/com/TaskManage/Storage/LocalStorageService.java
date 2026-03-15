package com.TaskManage.Storage;

import java.io.IOException;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

import java.util.UUID;

import java.nio.file.Paths;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import org.springframework.beans.factory.annotation.Autowired;

@Service
public class LocalStorageService implements StorageService{
    @Autowired
    private Cloudinary cloudinary;
    private final Path base = Paths.get("upload");

    public LocalStorageService() {
        try {
            Files.createDirectories(base);
        } catch (IOException e) {
            throw new RuntimeException("Failed to create base directory", e);
        }
    }
    @Override
    public String store(MultipartFile file, String folder) {
        try {
            Path dir = base.resolve(folder);
            Files.createDirectories(dir);
            String name = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
            Path path = dir.resolve(name);
            Files.copy(file.getInputStream(), path,StandardCopyOption.REPLACE_EXISTING);
            return path.toString();
        } catch (IOException e) {
            throw new RuntimeException("Failed to store file", e);
        }
    }

    @Override
    public byte[] read(String storagePath) {
        try{
            return Files.readAllBytes(Paths.get(storagePath));
        }catch(IOException e){
            throw new RuntimeException("Failed to read file", e);
        }
    }
    @Override
    public void delete(String publicId) {
        try {
            cloudinary.uploader().destroy(publicId, ObjectUtils.emptyMap());
        } catch (IOException e) {
            throw new RuntimeException("Failed to delete file", e);
        }
    }
}
