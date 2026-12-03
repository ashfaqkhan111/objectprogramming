package prtc.prtc1;

import java.util.*;

public interface EmployeeRepository {
    void add(Employee employee);
    Employee findById(int id);
    List<Employee> findAll();
    void remove(int id);
    
}
