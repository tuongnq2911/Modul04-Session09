package example.api_webservice_session09.repository;

import example.api_webservice_session09.model.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);
    Optional<Employee> findByEmail(String email);
}
