package com.model.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.model.entity.HairAnalysis;
import com.model.entity.User;

@Repository
public interface HairAnalysisRepository extends JpaRepository<HairAnalysis, Long> {

    List<HairAnalysis> findByUser(User user);

}