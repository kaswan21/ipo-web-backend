package com.ipo.ipomanagementplatform.repository;

import com.ipo.ipomanagementplatform.entity.Ipo;
import com.ipo.ipomanagementplatform.entity.IpoStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IpoRepository extends JpaRepository<Ipo, Long> {

    List<Ipo> findByStatus(IpoStatus status);

    List<Ipo> findByCompanyId(Long companyId);
}
