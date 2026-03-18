package example.api_webservice_session09.service.impl;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import example.api_webservice_session09.exception.InvalidFileException;
import example.api_webservice_session09.service.iService.CloudinaryService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@Service
public class CloudinaryServiceImpl implements CloudinaryService {
    private static final long MAX_IMAGE_SIZE = 2 * 1024 * 1024;//2MB
    private static final long MAX_PDF_SIZE = 5 * 1024 * 1024;// %MB
    private static final Set<String> IMAGE_EXTENSIONS = Set.of("jpg", "jpeg", "png");
    private static final Set<String> PDF_EXTENSIONS = Set.of("pdf");

    private static final Set<String> IMAGE_CONTENT_TYPES = Set.of(
            "image/jpeg",
            "image/jpg",
            "image/png"
    );
    private static final Set<String> PDF_CONTENT_TYPES = Set.of("application/pdf");

    private final Cloudinary cloudinary;
    public CloudinaryServiceImpl(Cloudinary cloudinary) {
        this.cloudinary = cloudinary;
    }

    @Override
    public String uploadImage(MultipartFile file, String folder) throws IOException {
        validateFileNotNull(file);
        validateMaxSize(file, MAX_IMAGE_SIZE);
        validateExtensionIfPresent(file, IMAGE_EXTENSIONS);
        validateContentType(file, IMAGE_CONTENT_TYPES);

        return uploadToCloudinary(file,folder,"image");
    }

    @Override
    public String uploadPdf(MultipartFile file, String folder) throws IOException {
        validateFileNotNull(file);
        validateMaxSize(file, MAX_PDF_SIZE);
        validateExtensionIfPresent(file, PDF_EXTENSIONS);
        validateContentType(file, PDF_CONTENT_TYPES);

        return uploadToCloudinary(file,folder,"raw");

    }

    private String uploadToCloudinary(MultipartFile file, String folder,String resourceType) throws IOException {
        Map<?,?> result = cloudinary.uploader().upload(
                file.getBytes(),
                ObjectUtils.asMap(
                        "folder",folder,
                        "resource_type", resourceType,
                        "public_id", UUID.randomUUID().toString()
                )
        );
        Object secureUrl = result.get("secure_url");
        if (secureUrl == null) {
            throw new InvalidFileException("Tải file thất bại");
        }
        return secureUrl.toString();
    }

    // File không tồn tại
    private void validateFileNotNull(MultipartFile file){
        if(file == null ||  file.isEmpty()){
            throw new InvalidFileException("File không được để trống");
        }
    }
    // Kích thước file
    private void validateMaxSize(MultipartFile file, long maxSize){
        if(file.getSize() > maxSize){
            throw new InvalidFileException("Kích thước file vượt quá giới hạn cho phép");
        }
    }

    // Kiểm tra tên định dạng
    private void validateExtensionIfPresent(MultipartFile file,Set<String> allowedExtensions){
        String filename = file.getOriginalFilename();
        if (filename == null || filename.isBlank()){
            return;
        }
        int lastDotIndex = filename.lastIndexOf('.');
        if (lastDotIndex == -1){
            throw new InvalidFileException("Tên file không hợp lệ 1");
        }

        String extension = filename.substring(lastDotIndex + 1).toLowerCase().trim();
        if (!allowedExtensions.contains(extension)){
            throw new InvalidFileException("Định dạng file không hợp lệ");
        }
    }
    private void validateContentType(MultipartFile file, Set<String> allowedContentTypes){
        String contentType = file.getContentType();

        if(contentType == null || contentType.isBlank()){
            throw new InvalidFileException("Không xác định được loại file");
        }

        String normalizedContentType = contentType.toLowerCase().trim();

        if (!allowedContentTypes.contains(normalizedContentType)){
            throw new InvalidFileException("Content-Type của file không hợp lệ");
        }
    }
    private void debugFile(MultipartFile file) {
        System.out.println("===== FILE DEBUG =====");
        System.out.println("Original filename: " + (file != null ? file.getOriginalFilename() : null));
        System.out.println("Content type     : " + (file != null ? file.getContentType() : null));
        System.out.println("Size             : " + (file != null ? file.getSize() : null));
        System.out.println("======================");
    }
}
