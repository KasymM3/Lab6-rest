package kz.lab6.lab6.Service;


import kz.lab6.lab6.Entity.ApplicationRequest;
import kz.lab6.lab6.Entity.Operators;

import java.util.List;

public interface OperatorsService {
    List<Operators> findAll();

    void save(Operators operators);

    ApplicationRequest assignOperators(Long id, List<Long> ids);
}
