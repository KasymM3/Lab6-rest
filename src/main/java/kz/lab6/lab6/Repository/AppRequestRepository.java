package kz.lab6.lab6.Repository;

import jakarta.transaction.Transactional;
import kz.lab6.lab6.Entity.ApplicationRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public interface AppRequestRepository extends JpaRepository<ApplicationRequest,Long> {

}
