package com.example.denemeStaj.Repository;

import com.example.denemeStaj.Entity.AdressEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AdressRepository extends JpaRepository<AdressEntity, Long> {


  List<AdressEntity> findByIsActv(Long i);
}
