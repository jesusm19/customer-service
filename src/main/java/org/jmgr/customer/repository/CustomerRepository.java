package org.jmgr.customer.repository;

import java.util.List;

import org.jmgr.customer.entity.Customer;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped 
public class CustomerRepository {

    @Inject
    EntityManager entityManager;

    @Transactional
    public void createCustomer(Customer customer){
        entityManager.persist(customer);
    }

    @Transactional
    public void deleteCustomer(Customer customer){
        entityManager.remove(entityManager.contains(customer) ? customer : entityManager.merge(customer));
    }

    @Transactional
    public List<Customer> listCustomers(){
        List<Customer> listCustomers = entityManager.createQuery("from Customer c", Customer.class).getResultList();
        return listCustomers;
    }
    @Transactional
    public Customer findCustomerById(Long Id){
        return entityManager.find(Customer.class, Id);
    }
    @Transactional
    public void updateCustomer(Customer customer){
        entityManager.merge(customer);
    }
}
