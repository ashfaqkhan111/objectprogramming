package prtc.prtc1;

import java.util.*;

public class InMemoryEmployeeRepository implements EmployeeRepository {

    private List<Employee> employees = new ArrayList<>();
    private Map<Integer, Employee> employeeMap = new HashMap<>();

    @Override 
    public void add(Employee employee){
        if(employeeMap.containsKey(employee.getId())){
            throw new IllegalArgumentException("Employee ID already exists.");
        }
        employees.add(employee);
        employeeMap.put(employee.getId(), employee);
    }

    @Override 
    public Employee findById(int id){

        return employeeMap.get(id);

    }

    @Override 
    public List<Employee> findAll(){
        return new ArrayList<>(employees);
    }

    @Override 
    public void remove(int id){
        Employee employee = employeeMap.remove(id);

        if(employee != null){
            employees.remove(employee);
        }
    }
    
}
