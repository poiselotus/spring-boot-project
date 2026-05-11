package com.marcel.order.service;

import com.marcel.order.dto.Customer;
import com.marcel.order.entity.Order;
import com.marcel.order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private RestTemplate restTemplate;

    // URL TO REPRESENT CUSTOMER MICROSERVICE
    private final String CUSTOMER_URL = "http://localhost:8088/customers";

    // CREATE CUSTOMER
    public Customer createCustomer(Customer customer) {
        return restTemplate.postForObject(CUSTOMER_URL, customer, Customer.class);
    }

    // UPDATE CUSTOMER
    public void updateCustomer(Long id, Customer customer) {
        restTemplate.put(CUSTOMER_URL + "/" + id, customer);
    }

    // DELETE CUSTOMER
    public void deleteCustomer(Long id) {
       restTemplate.delete(CUSTOMER_URL + "/" + id);
    }

    public Map<String, Object> createOrder(Order order) {
       // customer microservice url
         String url = "http://localhost:8081/customers/" + order.getCustomerId(); // Example customer ID

        // make a call to customer microservice to get customer details
        // Customer customer = restTemplate.getForObject(url, Customer.class);

        Order saveOrder = orderRepository.save(order);

        // combine order and customer details in response
         Map<String, Object> response = new HashMap<>();
         response.put("order", saveOrder);
//            response.put("customer", customer);
        return response;
    }
}
