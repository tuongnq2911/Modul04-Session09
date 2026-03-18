package example.api_webservice_session09.model.dto.response;

import example.api_webservice_session09.model.entity.Department;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class EmployeeResponseDTO {
    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private BigDecimal salary;
    private String avatarUrl;
    private Long departmentId;
    private String departmentName;
}
