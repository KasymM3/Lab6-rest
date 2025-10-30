package kz.lab6.lab6.Service;

import kz.lab6.lab6.Entity.Courses;

import java.util.List;

public interface CoursesService {
    List<Courses> findAll();

    void save(Courses courses);

    boolean deleteCourseById(Long id);
}
