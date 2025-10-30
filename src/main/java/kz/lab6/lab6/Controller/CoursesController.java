package kz.lab6.lab6.Controller;

import kz.lab6.lab6.Entity.Courses;
import kz.lab6.lab6.ServiceImpl.CoursesServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/courses")
public class CoursesController {

    public final CoursesServiceImpl coursesService;

    @GetMapping("/")
    public ResponseEntity<?> allCourses(){
        List<Courses> list= coursesService.findAll();
        if(Objects.isNull(list)){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        return ResponseEntity.ok(list);
    }

    @PostMapping("/")
    public ResponseEntity<?> addCourse(@RequestBody Courses courses){
        if(Objects.isNull(courses)){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        coursesService.save(courses);
        return ResponseEntity.ok(courses);
    }

    @DeleteMapping("/{id}")
    public String deleteCourse(@PathVariable Long id){
        boolean deleted =  coursesService.deleteCourseById(id);
        if(deleted){
            return "курс успешно удален ";
        }else {
            return "Такой курс не был найден";
        }
    }
}
