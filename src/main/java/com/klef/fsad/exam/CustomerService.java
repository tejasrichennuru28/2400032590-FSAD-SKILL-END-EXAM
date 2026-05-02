package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Date;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository repo;

    public void insertCustomer() {
        CustomerAccount c = new CustomerAccount();
        c.setName("Teju");
        c.setDescription("Demo");
        c.setDate(new Date());
        c.setStatus("ACTIVE");

        repo.save(c);
        System.out.println("Inserted Successfully");
    }

    public void updateCustomer(int id) {
        CustomerAccount c = repo.findById(id).orElse(null);

        if (c != null) {
            c.setName("Updated Name");
            c.setStatus("INACTIVE");
            repo.save(c);
            System.out.println("Updated Successfully");
        } else {
            System.out.println("Record Not Found");
        }
    }
}