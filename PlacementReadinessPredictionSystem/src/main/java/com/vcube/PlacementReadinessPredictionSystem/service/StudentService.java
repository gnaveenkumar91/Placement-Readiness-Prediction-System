package com.vcube.PlacementReadinessPredictionSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.PlacementReadinessPredictionSystem.entity.Student;
import com.vcube.PlacementReadinessPredictionSystem.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    public Student saveStudent(Student student) {
        student.setPlacementStatus(calculatePlacementStatus(student));
        return repo.save(student);
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public Student getStudentById(int id) {
        return repo.findById(id).orElse(null);
    }

    public Student updateStudent(Student student) {
        student.setPlacementStatus(calculatePlacementStatus(student));
        return repo.save(student);
    }

    public void deleteStudent(int id) {
        repo.deleteById(id);
    }

    private String calculatePlacementStatus(Student s) {
        int total = s.getAptitudeScore()
                + s.getCommunicationScore()
                + s.getMockInterviewScore()
                + s.getResumeScore();

        if (s.getCgpa() >= 7.5 && total >= 300) {
            return "Ready for Placement";
        } else if (s.getCgpa() >= 6.5 && total >= 220) {
            return "Need Improvement";
        } else {
            return "High Risk";
        }
    }
}
