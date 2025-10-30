package kz.lab6.lab6.Controller;


import kz.lab6.lab6.Entity.ApplicationRequest;
import kz.lab6.lab6.ServiceImpl.AppRequestServiceImpl;
import kz.lab6.lab6.ServiceImpl.CoursesServiceImpl;
import kz.lab6.lab6.ServiceImpl.OperatorsServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/requests")
public class AppRequestController {

    private final AppRequestServiceImpl appRequestService;

    private final CoursesServiceImpl coursesService;

    private final OperatorsServiceImpl operatorsService;


    @GetMapping("/")
    public ResponseEntity<?> allRequests(){

        List<ApplicationRequest> list = appRequestService.findAll();
        if(list.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> requestById(@PathVariable Long id){
        ApplicationRequest applicationRequest = appRequestService.findById(id);
        if(Objects.isNull(applicationRequest)){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(applicationRequest,HttpStatus.OK);
    }


    @PostMapping("/")
    public ResponseEntity<?> addNew(@RequestBody ApplicationRequest applicationRequest){
        appRequestService.add(applicationRequest);
        return new ResponseEntity<>(applicationRequest,HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> save(@RequestBody ApplicationRequest applicationRequest){
        if(Objects.isNull(applicationRequest)){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        appRequestService.save(applicationRequest);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        boolean deleted = appRequestService.deleteById(id);
        if(!deleted){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
