package kz.lab6.lab6.ServiceImpl;


import kz.lab6.lab6.Entity.ApplicationRequest;
import kz.lab6.lab6.Repository.AppRequestRepository;
import kz.lab6.lab6.Service.AppRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AppRequestServiceImpl implements AppRequestService {

    private final AppRequestRepository appRequestRepository;



    public List<ApplicationRequest> findAll(){
        return appRequestRepository.findAll();
    }

    public void add(ApplicationRequest applicationRequest){
        applicationRequest.setHandled(false);
        appRequestRepository.save(applicationRequest);
    }

    public void save(ApplicationRequest applicationRequest){
        applicationRequest.setHandled(true);
        appRequestRepository.save(applicationRequest);
    }

    public ApplicationRequest findById(Long id){
        return appRequestRepository.findById(id).orElse(null);
    }

    public boolean deleteById(Long id){
        ApplicationRequest applicationRequest = findById(id);
        if(Objects.isNull(applicationRequest)){
            return false;
        }
        appRequestRepository.deleteById(id);
        return true;
    }
}
