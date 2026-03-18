package example.api_webservice_session09.service.impl;

import example.api_webservice_session09.exception.ResourceConflictException;
import example.api_webservice_session09.model.dto.request.DepartmentRequestDTO;
import example.api_webservice_session09.model.dto.response.DepartmentResponseDTO;
import example.api_webservice_session09.model.entity.Department;
import example.api_webservice_session09.model.mapper.DepartmentMapper;
import example.api_webservice_session09.repository.DepartmentRepository;
import example.api_webservice_session09.service.iService.DepartmentService;
import org.springframework.stereotype.Service;

@Service
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository, DepartmentMapper departmentMapper) {
        this.departmentRepository = departmentRepository;
        this.departmentMapper = departmentMapper;
    }


    @Override
    public DepartmentResponseDTO createDepartment(DepartmentRequestDTO departmentRequestDTO) {
        if (departmentRepository.existsByName(departmentRequestDTO.getName())){
            throw new ResourceConflictException("Tên phòng ban đã tồn tại");
        }
        Department department = departmentMapper.toEntity(departmentRequestDTO);
        Department savedDepartment = departmentRepository.save(department);

        return  departmentMapper.toResponseDTO(savedDepartment);
    }
}
