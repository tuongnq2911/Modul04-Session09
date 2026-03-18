package example.api_webservice_session09.model.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class CandidateRequestDTO {
    @NotBlank(message = "Tên ứng viên không được để trống")
    private String name;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Định dạng email không đúng")
    private String email;

    private MultipartFile cvFile;
}
