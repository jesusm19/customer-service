package org.jmgr.customer.controller;

import java.util.List;

import org.jmgr.customer.entity.Product;
import org.jmgr.customer.service.ProductService;

import io.smallrye.common.annotation.Blocking;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;

@Path("/customer")
@Produces ("application/json")
@Consumes ("application/json")
public class ProductController {

    @Inject 
    private ProductService productService;

    @GET
    @Path("/products-graphql")
    @Blocking
    public List<Product> getProductsGrapQl() throws Exception {
        return productService.getAllProductsGraphql();
    }

    @GET
    @Path("/{Id}/product-graphql")
    @Blocking
    public Product getByIdProductGrapQl(@PathParam("Id") Long Id) throws Exception {
        return productService.getProductByIdGraphql(Id);
    }

}
