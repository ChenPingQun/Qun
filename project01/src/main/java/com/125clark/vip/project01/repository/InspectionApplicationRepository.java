package com._125clark.vip.project01.repository;

import com._125clark.vip.project01.entity.InspectionApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InspectionApplicationRepository extends JpaRepository<InspectionApplication, Long> {

    /**
     * 根据申请编号查询
     */
    Optional<InspectionApplication> findByApplicationNo(String applicationNo);

    /**
     * 检查申请编号是否存在
     */
    boolean existsByApplicationNo(String applicationNo);
}
