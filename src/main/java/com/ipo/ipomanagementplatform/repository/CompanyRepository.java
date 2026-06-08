package com.ipo.ipomanagementplatform.repository;

import com.ipo.ipomanagementplatform.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {
}
