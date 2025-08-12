package com.example.libelaryspringboot.controller;

import Models.Customer;
import com.example.libelaryspringboot.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
class CustomerController {
    CustomerService customerService;

    @Autowired
    CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/names")
    public List<String> getName() {
        return customerService.getNames();
    }

    @DeleteMapping
    public void deleteCustomer(@RequestParam("name") String name) {
        customerService.deleteCustomer(name);
    }

    @PutMapping
    public void addCustomer(@RequestParam("name") String name,
                            @RequestParam("surname") String surname,
                            @RequestParam("age") Integer age) {
        customerService.addCustomer(new Customer(name, surname, age));

    }
}
