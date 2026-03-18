package example.api_webservice_session09.model.mapper;

import example.api_webservice_session09.model.dto.request.DepartmentRequestDTO;
import example.api_webservice_session09.model.dto.response.DepartmentResponseDTO;
import example.api_webservice_session09.model.entity.Department;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DepartmentMapper {
    // Chuyen E -> DTO
    DepartmentResponseDTO toResponseDTO(Department department);
    List<DepartmentResponseDTO> toResponseDTOList(List<Department> departmentList);

    // Chuyen DTO -> Entity
    Department toEntity(DepartmentRequestDTO departmentRequestDTO);
}
