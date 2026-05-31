package com.winter.minor.service;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductOrderRepository extends JpaRepository<ProductOrder, Long>{
    List<ProductOrder> findByMember(Member member);
    List<ProductOrder> findByProduct(Product product);
}
