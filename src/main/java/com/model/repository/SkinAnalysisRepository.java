package com.model.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.model.entity.SkinAnalysis;
import com.model.entity.User;

@Repository
public interface SkinAnalysisRepository extends JpaRepository<SkinAnalysis, Long> {

    List<SkinAnalysis> findByUser(User user);

}