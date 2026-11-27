package org.jmgr.customer.graphql;

import java.util.List;

import org.eclipse.microprofile.graphql.Description;
import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Mutation;
import org.eclipse.microprofile.graphql.Name;
import org.eclipse.microprofile.graphql.Query;
import org.jmgr.customer.entity.Customer;
import org.jmgr.customer.service.CustomerService;

import jakarta.inject.Inject;

@GraphQLApi
public class CustomerResource {

    @Inject 
    private CustomerService customerService;

    @Query("allCustomers") 
    @Description ("Get all customers from database")
    public List<Customer> getAllCustomer(){
        return customerService.listCustomers();
    }

    @Query("customer")
    @Description("Get a customer")
    public Customer getCustomer(@Name("id") Long id){
        return customerService.findCustomerById(id);
    }

    @Mutation
    public Customer addCustomer(Customer customer){
        return customerService.createCustomer(customer);
    }

    @Mutation
    public boolean deleteCustomer(@Name("id") Long id){
        return customerService.deleteCustomer(id);
    }

}
