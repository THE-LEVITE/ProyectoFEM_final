package com.sena.adso.repository;

import com.sena.adso.model.TipoPrestamoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TipoPrestamoRepository extends JpaRepository<TipoPrestamoModel, Integer> {

}