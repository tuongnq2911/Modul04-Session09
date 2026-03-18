package example.api_webservice_session09.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "candidates")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class Candidate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", length = 100,nullable = false)
    private String name;

    @Column(name = "email",length = 100,nullable = false)
    private String email;

    @Column(name = "cv_url",nullable = false)
    private String cvUrl;
}
