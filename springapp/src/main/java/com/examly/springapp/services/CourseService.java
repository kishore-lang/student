package com.examly.springapp.services;
import java.util.List;import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.entities.Course;
import com.examly.springapp.repositories.CourseRepository;
@Service
public class CourseService{   
   @Autowired    private CourseRepository courserepository;  
     public List<Course> getAllCourse()    {      
        return courserepository.findAll();    }    public Course createCourse (Course course)    {        return courserepository.save(course);    }    public Course getCourseById(Long id)    {        return courserepository.findById(id).orElse(null);    }    public Course updateCourse(Long id,Course cordetails)    {        Optional<Course> optionalCour=courserepository.findById(id);        if(optionalCour.isPresent())        {            Course course=optionalCour.get();            course.setId(cordetails.getId());            course.setTitle(cordetails.getTitle());            course.setLevel(cordetails.getLevel());            course.setDescription(cordetails.getDescription());            course.setLanguage(cordetails.getLanguage());            course.setEnrolledUsers(cordetails.getEnrolledUsers());            return courserepository.save(course);        }        return null;    }    public boolean deleteCourse(Long id)    {    
     if(courserepository.existsById(id))       {      
        courserepository.deleteById(id);        return true;       }        return false;    }    public List<Course>getCoursesByLevel(String level )    {        return courserepository.findCoursesByLevel(level);    }    }