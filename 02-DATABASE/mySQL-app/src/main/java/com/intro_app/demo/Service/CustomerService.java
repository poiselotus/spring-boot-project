package com.intro_app.demo.Service;

import com.intro_app.demo.Entity.Customer;

import java.util.List;

public interface CustomerService {

    Customer createCustomer(Customer customer);

    List<Customer> getAllCustomers();

    Customer updateCustomer(Integer id, Customer customer);

    Customer getCustomerById(Integer id);

    void deleteCustomer(Integer id);


}
