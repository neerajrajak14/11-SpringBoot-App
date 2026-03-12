package in.ashokit;

import java.util.Arrays;
import java.util.List;
import in.ashokit.repository.AddressRepository;
import in.ashokit.repository.EmployeeRepository;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.ashokit.entity.Address;
import in.ashokit.entity.Employee;

@SpringBootApplication
public class Application {
	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
	
//(p) 		EmployeeRepository employeeRepository = context.getBean(EmployeeRepository.class);
		
//(p) 	AddressRepository addressRepository = context.getBean(AddressRepository.class);
	      EmployeeRepository empRepository  = context.getBean(EmployeeRepository.class);
	
		Employee e =  new Employee();
		e.setEmpName("Alice");
        e.setEmpSalary(12000.00);
        
        Address a1 = new Address();
        a1.setCity("Singapure");
        a1.setState("Morrice");
        a1.setCountry("America");
        a1.setEmp(e);               // this address belongs to employee so i have mention here as obeject of employee	

        
        Address a2 = new Address();
        a2.setCity("Delhi");
        a2.setState("Delhi");
        a2.setCountry("India");
        a2.setEmp(e);
       
       List<Address> addrList = Arrays.asList(a1, a2);          // two address object i am convirting into list object and List am seting the employee 
       e.setAddr(addrList);
       
//      
//      EmployeeRepository empRepository  = context.getBean(EmployeeRepository.class);
//       empRepository.save(e);
// 
	      empRepository.findById(1);
       System.out.println("Record is created");
        
	}

}
