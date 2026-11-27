package org.jmgr.customer.controller;

import java.util.List;

import org.jmgr.customer.entity.Customer;
import org.jmgr.customer.service.CustomerService;

import io.smallrye.common.annotation.Blocking;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Response;

@Path("/customer")
@Produces("application/json")
@Consumes("application/json")
public class CustomerController {

    @Inject
    private CustomerService customerService;

    @GET
    @Blocking
    public List<Customer> list() {
        return customerService.listCustomers();
    }

    @GET
    @Path("/{Id}")
    @Blocking
    public Customer getById(@PathParam("Id") Long id) {
        return customerService.findCustomerById(id);
    }

    @GET
    @Path("/{Id}/product")
    @Blocking
    public Uni<Customer> getByIdProduct(@PathParam("Id") Long id) {
        return customerService.getByIdProduct(id);
    }

    @POST
    @Blocking
    public Response add(Customer customer) {
        Customer createdCustomer = customerService.createCustomer(customer);
        return Response.status(Response.Status.CREATED).entity(createdCustomer).build();
    }

    @DELETE
    @Path("/{Id}")
    @Blocking
    public Response delete(@PathParam("Id") Long id) {
        return Response.ok(customerService.deleteCustomer(id)).build();
    }
    @PUT
    @Blocking
    public Response update(Customer customer) {
        customerService.updateCustomer(customer);
        return Response.ok().build();
    }

}
