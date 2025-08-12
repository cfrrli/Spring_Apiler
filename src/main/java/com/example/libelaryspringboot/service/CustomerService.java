package com.example.libelaryspringboot.service;

import Models.Customer;
import org.apache.catalina.webresources.ClasspathURLStreamHandler;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerService {
    private static List<Customer> list;

    {
        list = new ArrayList<>();
        list.add(new Customer("Oguz", "Ceferli", 23));
        list.add(new Customer("Eli", "Qasimov", 25));
        list.add(new Customer("Ehmed", "Qafarli", 63));
        list.add(new Customer("Sahil", "Qarayev", 43));
        list.add(new Customer("Turqut", "Memmedov", 33));
    }

    public List<String> getNames() {
        return list.stream().map(Customer::getName).toList();
    }

    public void deleteCustomer(String name) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getName().equals(name)) {
                list.remove(i);
            }
        }
    }


    public void addCustomer(Customer customer) {
        list.add(customer);
    }
}
