package kz.lab6.lab6.ServiceImpl;

import kz.lab6.lab6.Entity.Courses;
import kz.lab6.lab6.Repository.CoursesRepository;
import kz.lab6.lab6.Service.CoursesService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class CoursesServiceImpl implements CoursesService {

    private final CoursesRepository coursesRepository;

    public List<Courses> findAll(){
        return coursesRepository.findAll();
    }

    @Override
    public void save(Courses courses) {
        coursesRepository.save(courses);
    }

    public boolean deleteCourseById(Long id){
        Courses courses = coursesRepository.findById(id).orElse(null);

        if(Objects.isNull(courses)){
            return false;
        }
        coursesRepository.deleteById(id);
        return true;
    }
}
