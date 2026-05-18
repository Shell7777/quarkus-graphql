package org.acme.dto;

import java.sql.Timestamp;

import org.acme.models.Customer;

public record CustomerDTO(
    Short id,
    String firstName,
    String lastName,
    String email,
    boolean active,
    Byte storeId,
    Short addressId,
    Timestamp createDate,
    Timestamp lastUpdate
) {
    public static CustomerDTO from(Customer c) {
        return new CustomerDTO(
            c.getCustomerId(),
            c.getFirstName(),
            c.getLastName(),
            c.getEmail(),
            c.isActive(),
            c.getStore()   != null ? c.getStore().getStoreId()     : null,
            c.getAddress() != null ? c.getAddress().getAddressId() : null,
            c.getCreateDate(),
            c.getLastUpdate()
        );
    }
}
