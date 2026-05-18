package org.acme.repository;

import java.util.List;

import org.acme.dto.CustomerDTO;
import org.acme.interfaces.ICustomerService;
import org.acme.models.Customer;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class CustomerService implements ICustomerService {

    @Inject
    EntityManager em;

    @Override
    public List<CustomerDTO> getAllCustomers() {
        return em.createQuery("SELECT c FROM Customer c", Customer.class)
                 .getResultList()
                 .stream()
                 .map(CustomerDTO::from)
                 .toList();
    }

    @Override
    public CustomerDTO getCustomer(Long id) {
        Customer c = em.find(Customer.class, id.shortValue());
        return c != null ? CustomerDTO.from(c) : null;
    }
}
