package example.api_webservice_session09.model.mapper;

import example.api_webservice_session09.model.dto.request.EmployeeRequestDTO;
import example.api_webservice_session09.model.dto.response.EmployeeResponseDTO;
import example.api_webservice_session09.model.entity.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {
    // Chuyen E -> DTO
    @Mapping(source = "department.id",target = "departmentId")
    @Mapping(source = "department.name",target = "departmentName")
    EmployeeResponseDTO toResponseDTO(Employee employee);
    List<EmployeeResponseDTO> toResponseDTOList(List<Employee> employees);
    // Chuyen DTO -> Entity
    // Bo qua truong avata vi khong Map duoc multipartfile
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "department", ignore = true)
    @Mapping(target = "avatarUrl", ignore = true)
    Employee toEntity(EmployeeRequestDTO employeeRequestDTO);
}
