package org.acme.resource;

import java.util.List;

import org.acme.dto.CustomerDTO;
import org.acme.interfaces.ICustomerService;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/customers")
@Produces(MediaType.APPLICATION_JSON)
public class CustomerResource {

    @Inject
    ICustomerService service;

    @GET
    public List<CustomerDTO> all() {
        return service.getAllCustomers();
    }

    @GET
    @Path("/{id}")
    public CustomerDTO one(@PathParam("id") Long id) {
        return service.getCustomer(id);
    }
}
