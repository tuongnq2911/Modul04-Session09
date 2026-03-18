package example.api_webservice_session09.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
@Table(name = "departments")
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name",length = 100,nullable = false,unique = true)
    private String name;

    @Column(name = "description")
    private String description;

    @OneToMany(mappedBy = "department",fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Employee> employees;
}
