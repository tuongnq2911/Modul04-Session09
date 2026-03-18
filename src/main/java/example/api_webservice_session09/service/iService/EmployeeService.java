package example.api_webservice_session09.service.iService;

import example.api_webservice_session09.model.dto.request.EmployeeRequestDTO;
import example.api_webservice_session09.model.dto.response.EmployeeResponseDTO;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface EmployeeService {
    EmployeeResponseDTO createEmployee(EmployeeRequestDTO employeeRequestDTO);
    EmployeeResponseDTO updateAvatar(Long employeeId, MultipartFile avatarFile) throws IOException;
}
