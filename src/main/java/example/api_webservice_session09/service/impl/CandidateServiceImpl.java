package example.api_webservice_session09.service.impl;

import example.api_webservice_session09.model.dto.request.CandidateRequestDTO;
import example.api_webservice_session09.model.dto.response.CandidateResponseDTO;
import example.api_webservice_session09.model.entity.Candidate;
import example.api_webservice_session09.model.mapper.CandidateMappper;
import example.api_webservice_session09.repository.CandidateRepository;
import example.api_webservice_session09.service.iService.CandidateService;
import example.api_webservice_session09.service.iService.CloudinaryService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class CandidateServiceImpl implements CandidateService {
    private final CandidateRepository candidateRepository;
    private final CandidateMappper candidateMappper;
    private final CloudinaryService cloudinaryService;

    public CandidateServiceImpl(CandidateRepository candidateRepository,
                                CandidateMappper candidateMappper,
                                CloudinaryService cloudinaryService) {
        this.candidateRepository = candidateRepository;
        this.candidateMappper = candidateMappper;
        this.cloudinaryService = cloudinaryService;
    }


    @Override
    @Transactional(rollbackOn =  Exception.class)
    public CandidateResponseDTO apply(CandidateRequestDTO candidateRequestDTO) throws IOException {
        String cvUrl = cloudinaryService.uploadPdf(candidateRequestDTO.getCvFile(), "candidates/cvs");

        Candidate candidate = Candidate.builder()
                .name(candidateRequestDTO.getName())
                .email(candidateRequestDTO.getEmail())
                .cvUrl(cvUrl).build();

        Candidate savedCandidate = candidateRepository.save(candidate);
        return candidateMappper.toResponseDTO(savedCandidate);
    }
}
