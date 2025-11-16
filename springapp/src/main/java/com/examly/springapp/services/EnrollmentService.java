package com.examly.springapp.services;
import java.util.List;import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.examly.springapp.entities.Enrollment;
import com.examly.springapp.repositories.EnrollmentRepository;
@Service
public class EnrollmentService {   
     @Autowired    private EnrollmentRepository enrollmentRepository;    public List<Enrollment> getEnrollmentsByUserId(Long userId) {        List<Enrollment> enrollments = enrollmentRepository.findByUser_Id(userId);       
     System.out.println("Enrollments for user ID " + userId + ": " + enrollments);   
          return enrollments;   
         }    public List<Enrollment> getAllEnrollment() {        return enrollmentRepository.findAll();    }    public Enrollment getEnrollmentById(Long id) {        return enrollmentRepository.findById(id).orElse(null);    }    public Enrollment createEnrollment(Enrollment enrollment) {        return enrollmentRepository.save(enrollment);    }    public Enrollment updateEnrollment(Long id, Enrollment enrolldetails) {        Optional<Enrollment> optionalEnrollment = enrollmentRepository.findById(id);        if (optionalEnrollment.isPresent()) {            Enrollment enrollment = optionalEnrollment.get();            enrollment.setUser(enrolldetails.getUser());            enrollment.setCourse(enrolldetails.getCourse());            enrollment.setProgressPercentage(enrolldetails.getProgressPercentage());            enrollment.setEnrollmentDate(enrolldetails.getEnrollmentDate());            return enrollmentRepository.save(enrollment);        }        return null;    }    @Transactional    public boolean deleteEnrollment(Long id) {    Optional<Enrollment> enrollmentOpt = enrollmentRepository.findById(id);   
             if (enrollmentOpt.isPresent()) {   
         Enrollment enrollment = enrollmentOpt.get();   
     enrollment.getUser().getEnrollments().remove(enrollment);           
      enrollment.getCourse().getEnrolledUsers().remove(enrollment);                    enrollmentRepository.delete(enrollment);                            return true;                                }        return false;         }    public boolean enrollmentExists(Long id) {        return enrollmentRepository.existsById(id);    }}