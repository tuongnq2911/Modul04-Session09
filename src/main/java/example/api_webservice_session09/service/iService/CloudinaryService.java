package example.api_webservice_session09.service.iService;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface CloudinaryService {
    String uploadImage(MultipartFile file,String folder) throws IOException;
    String uploadPdf(MultipartFile file,String folder) throws IOException;
}
