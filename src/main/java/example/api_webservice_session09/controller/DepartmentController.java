package example.api_webservice_session09.controller;

import example.api_webservice_session09.model.dto.request.DepartmentRequestDTO;
import example.api_webservice_session09.model.dto.response.DepartmentResponseDTO;
import example.api_webservice_session09.model.dto.response.ResponseWrapper;
import example.api_webservice_session09.service.iService.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/departments")
public class DepartmentController {
    @Autowired
    DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<ResponseWrapper<DepartmentResponseDTO>> createDepartment(
            @Valid @RequestBody DepartmentRequestDTO departmentRequestDTO){

        DepartmentResponseDTO responseDTO = departmentService.createDepartment(departmentRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(ResponseWrapper.success(responseDTO, "Tạo phòng ban thành công !", HttpStatus.CREATED.value()));
    }
}
