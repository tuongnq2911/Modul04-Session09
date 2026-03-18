package example.api_webservice_session09.controller;

import example.api_webservice_session09.model.dto.request.CandidateRequestDTO;
import example.api_webservice_session09.model.dto.response.CandidateResponseDTO;
import example.api_webservice_session09.model.dto.response.ResponseWrapper;
import example.api_webservice_session09.service.iService.CandidateService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/api/v1/candidates")
public class CandidateController {
    @Autowired
    CandidateService candidateService;

    @PostMapping(value = "/apply",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ResponseWrapper<CandidateResponseDTO>> apply(
            @Valid @ModelAttribute CandidateRequestDTO requestDTO
            )throws IOException {
        CandidateResponseDTO responseDTO = candidateService.apply(requestDTO);
        return ResponseEntity.ok(ResponseWrapper.success(responseDTO,"Nộp hồ sơ thành công !", HttpStatus.OK.value()));
    }
}
