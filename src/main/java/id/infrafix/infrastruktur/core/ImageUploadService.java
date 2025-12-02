package id.infrafix.infrastruktur.core;

import id.infrafix.infrastruktur.handler.InvalidFileException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class ImageUploadService {

    private final String uploadDir = "uploads"; // Directory to store uploaded images

    public String uploadImage(MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            throw new InvalidFileException("Failed to store empty file.");
        }

        // Create the upload directory if it doesn't exist
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // Generate a unique file name
        String originalFileName = file.getOriginalFilename();
        String fileExtension = "";
        if (originalFileName != null && originalFileName.contains(".")) {
            fileExtension = originalFileName.substring(originalFileName.lastIndexOf("."));
        }
        String uniqueFileName = UUID.randomUUID().toString() + fileExtension;

        // Save the file to the upload directory
        Path filePath = uploadPath.resolve(uniqueFileName);
        Files.copy(file.getInputStream(), filePath);

        return "/images/" + uniqueFileName; // Return the URL path to access the image
    }

    // You might want to add methods for deleting images, retrieving images, etc.
}
