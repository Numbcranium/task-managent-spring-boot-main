package com.stringcode.task_mgt.cloudinary.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
public class CloudinaryService {

    private final Cloudinary cloudinary;

    public CloudinaryService(Cloudinary cloudinary) {
        this.cloudinary = cloudinary;
    }

    /**
     * Upload file to Cloudinary under the specified folder.
     * Returns a map with keys: public_id, secure_url, bytes, format, resource_type
     */
    public Map<String, Object> upload(MultipartFile file, String folder) throws IOException {
        var params = ObjectUtils.asMap(
                "folder", folder,
                "resource_type", "image",
                "use_filename", true,
                "unique_filename", true,
                "overwrite", false
        );
        return cloudinary.uploader().upload(file.getBytes(), params);
    }

    /**
     * Destroy (delete) resource by publicId.
     * Returns result map.
     */
    public Map<String, Object> destroy(String publicId) throws IOException {
        return cloudinary.uploader().destroy(publicId, ObjectUtils.asMap("resource_type", "image"));
    }
}

