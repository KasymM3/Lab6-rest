package kz.lab6.lab6.Controller;

import kz.lab6.lab6.Entity.ApplicationRequest;
import kz.lab6.lab6.Entity.Operators;
import kz.lab6.lab6.ServiceImpl.OperatorsServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/operators")
public class OperatorController {
    private final OperatorsServiceImpl operatorsService;

    @GetMapping("/")
    public ResponseEntity<?> allOperators(){
        List<Operators> list= operatorsService.findAll();
        if(Objects.isNull(list)){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(list,HttpStatus.OK);
    }

    @PostMapping("/")
    public ResponseEntity<?> addOperator(@RequestBody Operators operators){
        operatorsService.save(operators);
        return new ResponseEntity<>(operators,HttpStatus.OK);
    }

    @PutMapping("/assign/{id}")
    public ResponseEntity<?> operator(@PathVariable Long id, @RequestBody List<Operators> operators){
        List<Long> ids = operators.stream().map(Operators::getId).toList();
        ApplicationRequest applicationRequest = operatorsService.assignOperators(id,ids);
        if(Objects.isNull(applicationRequest)){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(applicationRequest,HttpStatus.OK);
    }
}
