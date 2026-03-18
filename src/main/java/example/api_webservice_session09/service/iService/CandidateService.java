package example.api_webservice_session09.service.iService;

import example.api_webservice_session09.model.dto.request.CandidateRequestDTO;
import example.api_webservice_session09.model.dto.response.CandidateResponseDTO;
import example.api_webservice_session09.repository.CandidateRepository;

import java.io.IOException;

public interface CandidateService {
    CandidateResponseDTO apply(CandidateRequestDTO candidateRequestDTO) throws IOException;
}
