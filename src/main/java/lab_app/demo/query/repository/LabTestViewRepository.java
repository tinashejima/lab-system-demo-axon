package lab_app.demo.query.repository;


import lab_app.demo.query.model.LabTestView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface LabTestViewRepository extends JpaRepository<LabTestView, String> {
    boolean existsByPatientNameAndTestType(String patientName, String testType);

}
