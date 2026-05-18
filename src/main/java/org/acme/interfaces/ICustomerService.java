package org.acme.interfaces;

import java.util.List;

import org.acme.dto.CustomerDTO;

public interface ICustomerService {
    CustomerDTO getCustomer(Long id);
    List<CustomerDTO> getAllCustomers();
}
