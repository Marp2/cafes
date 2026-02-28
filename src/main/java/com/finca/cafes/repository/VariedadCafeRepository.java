package com.finca.cafes.repository;

import com.finca.cafes.entity.VariedadCafe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VariedadCafeRepository extends JpaRepository<VariedadCafe, Long> {

}