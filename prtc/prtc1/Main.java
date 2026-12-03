package prtc.prtc1;

public class Main {
    public static void main(String[] args) {
        EmployeeRepository repository = new InMemoryEmployeeRepository();

        repository.add(new Manager(1, "khan", 10000));
        repository.add(new Developer(2, "as", 90000));
        repository.add(new Designer(3, "kh", 870000));

        System.out.println("\nprint all employees");

        for (Employee employee : repository.findAll()){
            employee.DisplayInfo();

            System.out.println("Bonus : "+employee.calculateBonus());
        }

        System.out.println("\nsearch");

        Employee found = repository.findById(1);

        if(found != null){
            found.DisplayInfo();
        }

        System.out.println("\nremove");
        repository.remove(1);

        for(Employee employee : repository.findAll()){
            employee.DisplayInfo();
        }

    }
    
}
