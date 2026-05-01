package com.vcube.PlacementReadinessPredictionSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.PlacementReadinessPredictionSystem.entity.Student;


public interface StudentRepository extends JpaRepository<Student, Integer> {
}
