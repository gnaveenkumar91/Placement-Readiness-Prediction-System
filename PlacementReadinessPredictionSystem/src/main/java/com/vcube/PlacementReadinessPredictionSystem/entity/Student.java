package com.vcube.PlacementReadinessPredictionSystem.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "studentsdetails")
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String branch;
    private double cgpa;
    private String skills;
    private int aptitudeScore;
    private int communicationScore;
    private int mockInterviewScore;
    private int resumeScore;
    private String placementStatus;

   
}