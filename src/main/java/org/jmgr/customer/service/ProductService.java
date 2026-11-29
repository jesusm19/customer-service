package org.jmgr.customer.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import io.smallrye.graphql.client.GraphQLClient;
import io.smallrye.graphql.client.Response;
import io.smallrye.graphql.client.core.Document;
import io.smallrye.graphql.client.dynamic.api.DynamicGraphQLClient;
import static io.smallrye.graphql.client.core.Argument.arg;
import static io.smallrye.graphql.client.core.Argument.args;
import static io.smallrye.graphql.client.core.Document.document;
import static io.smallrye.graphql.client.core.Field.field;
import static io.smallrye.graphql.client.core.Operation.operation;

import java.util.List;

import org.jmgr.customer.entity.Product;

@ApplicationScoped
public class ProductService {

    @Inject 
    @GraphQLClient("product-dynamic-client")
    DynamicGraphQLClient dynamicGraphQLClient;

        public List<Product> getAllProductsGraphql() throws Exception{
        Document document = document(
            operation(
                field("allProducts",
                    field("id"),
                    field("name"),
                    field("description")
                )
            )
        );

        Response response =  dynamicGraphQLClient.executeSync(document);
        return response.getList(Product.class, "allProducts");
        
    }

    public Product getProductByIdGraphql(Long id)  throws Exception {
        Document document = document(
            operation(
                field("product",
                    args(arg("id", id)),
                    field("id"),
                    field("name"),
                    field("description")
                )
            )
        );

        Response response =  dynamicGraphQLClient.executeSync(document);
        return response.getObject(Product.class, "product");
    }

}
