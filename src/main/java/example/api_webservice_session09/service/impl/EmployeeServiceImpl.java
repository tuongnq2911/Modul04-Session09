package example.api_webservice_session09.service.impl;

import example.api_webservice_session09.exception.ResourceConflictException;
import example.api_webservice_session09.exception.ResourceNotFoundException;
import example.api_webservice_session09.model.dto.request.EmployeeRequestDTO;
import example.api_webservice_session09.model.dto.response.EmployeeResponseDTO;
import example.api_webservice_session09.model.entity.Department;
import example.api_webservice_session09.model.entity.Employee;
import example.api_webservice_session09.model.mapper.DepartmentMapper;
import example.api_webservice_session09.model.mapper.EmployeeMapper;
import example.api_webservice_session09.repository.DepartmentRepository;
import example.api_webservice_session09.repository.EmployeeRepository;
import example.api_webservice_session09.service.iService.CloudinaryService;
import example.api_webservice_session09.service.iService.EmployeeService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final EmployeeMapper employeeMapper;
    private final CloudinaryService cloudinaryService;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository, EmployeeMapper employeeMapper, CloudinaryService cloudinaryService) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.employeeMapper = employeeMapper;
        this.cloudinaryService = cloudinaryService;
    }

    @Override
    public EmployeeResponseDTO createEmployee(EmployeeRequestDTO employeeRequestDTO) {
        Department department = departmentRepository.findById(employeeRequestDTO.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy phòng ban với ID: " + employeeRequestDTO.getDepartmentId()));
        if (employeeRepository.existsByEmail(employeeRequestDTO.getEmail())) {
            throw new ResourceConflictException("Email đã tồn tại trong hệ thống");
        }
        if (employeeRepository.existsByPhone(employeeRequestDTO.getPhone())) {
            throw new ResourceConflictException("Số điện thoại đã tồn tại trong hệ thống");
        }
        Employee employee = employeeMapper.toEntity(employeeRequestDTO);
        employee.setDepartment(department);

        Employee savedEmployee = employeeRepository.save(employee);
        return employeeMapper.toResponseDTO(savedEmployee);
    }

    @Override
    public EmployeeResponseDTO updateAvatar(Long employeeId, MultipartFile avatarFile) throws IOException {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Không tìm thấy nhân viên với ID: " + employeeId));
        String avatarUrl = cloudinaryService.uploadImage(avatarFile,"employees/avatars");
        employee.setAvatarUrl(avatarUrl);

        Employee updatedEmployee = employeeRepository.save(employee);
        return employeeMapper.toResponseDTO(updatedEmployee);
    }
}
