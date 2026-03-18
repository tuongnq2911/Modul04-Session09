package example.api_webservice_session09.service.iService;

import example.api_webservice_session09.model.dto.request.DepartmentRequestDTO;
import example.api_webservice_session09.model.dto.response.DepartmentResponseDTO;

public interface DepartmentService {
    DepartmentResponseDTO createDepartment(DepartmentRequestDTO departmentRequestDTO);
}
