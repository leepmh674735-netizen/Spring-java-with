package com.winter.minor.service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProcuctRepository extends JpaRepository<Product, Long>{

}
