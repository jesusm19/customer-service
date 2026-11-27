package org.jmgr.customer.service;

import java.util.ArrayList;
import java.util.List;

import org.jmgr.customer.entity.Customer;
import org.jmgr.customer.entity.Product;
import org.jmgr.customer.repository.CustomerRepository;

import tools.jackson.core.JacksonException;
import io.smallrye.mutiny.Uni;
import io.vertx.core.json.JsonArray;
import io.vertx.ext.web.client.WebClientOptions;
import io.vertx.mutiny.core.Vertx;
import io.vertx.mutiny.ext.web.client.WebClient;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.ObjectMapper;

@ApplicationScoped
@Slf4j
public class CustomerService {

    @Inject 
    private CustomerRepository customerRespository;

    @Inject 
    Vertx vertx;

    private WebClient webClient;

    @PostConstruct 
    void initialize() {
        this.webClient = WebClient.create(
            vertx,
            new WebClientOptions()
                .setDefaultHost("localhost")
                .setDefaultPort(8082)
                .setSsl(false)
                .setTrustAll(true)
        );
    }

    public List<Customer> listCustomers() {
        return customerRespository.listCustomers();
    }

    public Customer findCustomerById(Long Id) {
        return customerRespository.findCustomerById(Id);
    }

    public Customer createCustomer(Customer customer) {
        return customerRespository.createCustomer(customer);
    }

    public boolean deleteCustomer(Long Id) {
        Customer customer = customerRespository.findCustomerById(Id);
        if (customer == null) {
            return false;
        }

        return customerRespository.deleteCustomer(customer);
    }

    public void updateCustomer(Customer customer) {
        Customer customerSaved = customerRespository.findCustomerById(customer.getId());
        if (customer != null && customer.getId()!=null) {
            customerSaved.setName(customer.getName());
            customerSaved.setAddress(customer.getAddress());
            customerRespository.updateCustomer(customerSaved);
        }



        customerRespository.updateCustomer(customer);
    }

    public Uni<Customer> getByIdProduct(Long id) {
        return Uni.combine().all().unis(getCustomerReactive(id), getAllProducts())
            .with((customer, products) -> {
                customer.getProducts().forEach(product ->{
                    products.forEach(p ->{
                        if(product.getId().equals(p.getId())){
                            product.setName(p.getName());
                            product.setDescription(p.getDescription());
                        }
                    });
                });
                return customer;
            });
        
    }

    private Uni<Customer> getCustomerReactive(Long id){
        Customer customer = customerRespository.findCustomerById(id);
        Uni<Customer> item = Uni.createFrom().item(customer);
        return item;
    }

    private Uni<List<Product>> getAllProducts(){
        return webClient.get(8082,"localhost", "/product")
            .send()
            .onFailure()
            .invoke(response -> log.error("Error recuperando productos: ", response))
            .onItem()
            .transform(response -> {
                List<Product> lista = new ArrayList<>();
                JsonArray objects = response.bodyAsJsonArray();

                ObjectMapper objectMapper = new ObjectMapper();

                objects.forEach(p -> {
                    try {
                        Product product =
                            objectMapper.readValue(p.toString(), Product.class);
                        lista.add(product);
                    } catch (JacksonException e) {
                        log.error("Error convirtiendo producto", e);
                    }
                });

            return lista;
        });
    }

}
