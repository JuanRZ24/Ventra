package com.juanrz24.ventra.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.juanrz24.ventra.model.Company;
import org.springframework.stereotype.Repository;


@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {
}
