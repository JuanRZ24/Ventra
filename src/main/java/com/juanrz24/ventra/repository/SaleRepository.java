package com.juanrz24.ventra.repository;

import com.juanrz24.ventra.model.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface SaleRepository extends JpaRepository<Sale,Long> {
}
