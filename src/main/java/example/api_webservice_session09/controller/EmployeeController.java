package example.api_webservice_session09.controller;

import example.api_webservice_session09.model.dto.request.EmployeeRequestDTO;
import example.api_webservice_session09.model.dto.response.EmployeeResponseDTO;
import example.api_webservice_session09.model.dto.response.ResponseWrapper;
import example.api_webservice_session09.service.iService.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {
    @Autowired
    EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<ResponseWrapper<EmployeeResponseDTO>> createEmployee(
            @Valid @RequestBody EmployeeRequestDTO employeeRequestDTO){
        EmployeeResponseDTO responseDTO = employeeService.createEmployee(employeeRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(ResponseWrapper.success(
                responseDTO,
                "Tạo mới nhân viên thành công !",
                HttpStatus.CREATED.value()));
    }

    @PutMapping(value = "/{id}/avatar",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ResponseWrapper<EmployeeResponseDTO>> updateAvatar(
            @PathVariable Long id,
            @RequestParam ("file")MultipartFile file
            ) throws IOException {
        EmployeeResponseDTO responseDTO = employeeService.updateAvatar(id, file);
        return  ResponseEntity.status(HttpStatus.OK).body(ResponseWrapper.success(responseDTO,
                "Cập nhật Avatar thành công !",
                HttpStatus.OK.value()));
    }
}
