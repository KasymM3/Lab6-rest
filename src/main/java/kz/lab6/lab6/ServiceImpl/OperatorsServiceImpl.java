package kz.lab6.lab6.ServiceImpl;

import kz.lab6.lab6.Entity.ApplicationRequest;
import kz.lab6.lab6.Entity.Operators;
import kz.lab6.lab6.Repository.OperatorsRepository;
import kz.lab6.lab6.Service.OperatorsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OperatorsServiceImpl implements OperatorsService {

    private final OperatorsRepository operatorsRepository;
    private final AppRequestServiceImpl appRequestService;

    public List<Operators> findAll(){
        return operatorsRepository.findAll();
    }

    public void save(Operators operators){
        operatorsRepository.save(operators);
    }

    public ApplicationRequest assignOperators(Long id, List<Long> ids){
        ApplicationRequest applicationRequest = appRequestService.findById(id);
        List<Operators> selected = operatorsRepository.findAllById(ids);
        applicationRequest.setOperators(selected);
        appRequestService.save(applicationRequest);
        return  applicationRequest;
    }

}
