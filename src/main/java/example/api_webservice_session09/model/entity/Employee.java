package example.api_webservice_session09.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "employees")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name",length = 100,nullable = false)
    private String fullName;

    @Column(name = "email",length = 100,unique = true,nullable = false)
    private String email;

    @Column(name = "phone",length = 12,unique = true,nullable = false)
    private String phone;

    @Column(name = "salary")
    private Double salary;

    @Column(name = "avatarUrl")
    private String avatarUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id",nullable = false)
    private Department department;
}
