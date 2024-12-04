package com.example.demo.bootsrap;

import com.example.demo.dao.CustomerRepository;
import com.example.demo.dao.DivisionRepository;
import com.example.demo.entities.Customer;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BootStrapData implements CommandLineRunner {

    private CustomerRepository customerRepository;
    private DivisionRepository divisionRepository;

    public BootStrapData(CustomerRepository customerRepository, DivisionRepository divisionRepository) {
        this.customerRepository = customerRepository;
        this.divisionRepository = divisionRepository;
    }

    @Override
    public void run(String... args) throws Exception{

        if(customerRepository.count() < 5) {

            Customer customer1 = new Customer();
            customer1.setFirstName("Daniel");
            customer1.setLastName("LeBlanc");
            customer1.setAddress("25 Lisgar Street");
            customer1.setPostal_code("24685");
            customer1.setPhone("(234)526-7543");
            customer1.setDivision(divisionRepository.findById(60L).orElse(null));

            Customer customer2 = new Customer();
            customer2.setFirstName("John");
            customer2.setLastName("Case");
            customer2.setAddress("33 Royal Street West");
            customer2.setPostal_code("32897");
            customer2.setPhone("(480)327-9976");
            customer2.setDivision(divisionRepository.findById(101L).orElse(null));

            Customer customer3 = new Customer();
            customer3.setFirstName("Jennifer");
            customer3.setLastName("Bell");
            customer3.setAddress("645 Wales Avenue");
            customer3.setPostal_code("75089");
            customer3.setPhone("(683)597-8643");
            customer3.setDivision(divisionRepository.findById(104L).orElse(null));

            Customer customer4 = new Customer();
            customer4.setFirstName("Michelle");
            customer4.setLastName("Todd");
            customer4.setAddress("358 Spring Blvd.");
            customer4.setPostal_code("98634");
            customer4.setPhone("(817)854-3215");
            customer4.setDivision(divisionRepository.findById(45L).orElse(null));

            Customer customer5 = new Customer();
            customer5.setFirstName("Nicholas");
            customer5.setLastName("Event");
            customer5.setAddress("877 Horizon Street");
            customer5.setPostal_code("55477");
            customer5.setPhone("(845)417-7401");
            customer5.setDivision(divisionRepository.findById(102L).orElse(null));

            customerRepository.save(customer1);
            customerRepository.save(customer2);
            customerRepository.save(customer3);
            customerRepository.save(customer4);
            customerRepository.save(customer5);

            System.out.println("Sample customers added to the database");
        }
        else {
            System.out.println("Database has existing customers.");
        }
    }
}
