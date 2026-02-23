package tn.esprit.tic.springbootproject.Services;

import tn.esprit.tic.springbootproject.Entities.Course;
import java.util.List;

public interface ICourseService {
    List<Course> getAllCourses();
    Course getCourseById(Long id);
    Course addCourse(Course c);
    void deleteCourse(Long id);
}