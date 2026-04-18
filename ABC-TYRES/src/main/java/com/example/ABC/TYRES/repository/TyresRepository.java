package com.example.ABC.TYRES.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ABC.TYRES.model.Tyres;

@Repository
public interface TyresRepository extends JpaRepository<Tyres,Integer>{

}
