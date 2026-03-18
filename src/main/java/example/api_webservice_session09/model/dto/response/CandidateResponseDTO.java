package example.api_webservice_session09.model.dto.response;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class CandidateResponseDTO {
    private Long id;
    private String name;
    private String email;
    private String cvUrl;
}
