package kz.lab6.lab6.Service;

import kz.lab6.lab6.Entity.ApplicationRequest;

import java.util.List;

public interface AppRequestService {

    List<ApplicationRequest> findAll();

    void add(ApplicationRequest applicationRequest);

    void save(ApplicationRequest applicationRequest);

    ApplicationRequest findById(Long id);

    boolean deleteById(Long id);
}
