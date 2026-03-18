package example.api_webservice_session09.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class DepartmentRequestDTO {
    @NotBlank(message = "Tên phòng ban không được để trống")
    @Size(min = 5,max = 50,message = "Tên phòng ban phải từ 5 đến 50 ký tự")
    private String name;

    @Size(max = 100, message = "Mô tả phòng ban không được quá 100 ký tự")
    private String description;
}
