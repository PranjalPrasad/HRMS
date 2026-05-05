package com.hrms.repository;
import com.hrms.entity.CareersEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CareersRepository extends JpaRepository<CareersEntity, Long> {

    List<CareersEntity> findByDept(String dept);

    List<CareersEntity> findByStatus(String status);

    List<CareersEntity> findByPriority(String priority);

    @Query("SELECT DISTINCT c.dept FROM CareersEntity c")
    List<String> findAllDepartments();
}
