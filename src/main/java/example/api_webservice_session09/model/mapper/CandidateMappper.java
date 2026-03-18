package example.api_webservice_session09.model.mapper;

import example.api_webservice_session09.model.dto.response.CandidateResponseDTO;
import example.api_webservice_session09.model.entity.Candidate;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CandidateMappper {
    CandidateResponseDTO toResponseDTO(Candidate candidate);
}
