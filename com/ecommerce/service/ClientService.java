package com.ecommerce.service;

import com.ecommerce.bean.Client;

public interface ClientService {
    /**
     * @author praveenkumar raja
     * @version 1.0
     * @since 2025-05-22
     */

    /**
     * Method user to add client in database
     * @param client
     */
    void addClient(Client client);

    /**
     * Method user to update client in database
     * @param client
     */
    void updateClient(Client client);

    /**
     * Method user to delete client in database
     * @param clientId
     */
    void deleteClient(int clientId);

    /**
     * Method user to get client by id
     * @param clientId
     * @return Client
     */
    Client getClientById(int clientId);

    /**
     * Method user to get client by email
     * @param email
     * @return Client
     */
    Client getClientByEmail(String email);

    /**
     * Method user to get client by phone
     * @param phone
     * @return Client
     */
    Client getClientByPhone(String phone);

    /**
     * Method user to get client by name
     * @param clientId, password
     * @return Client
     */
    boolean isClientExists(int clientId,String password);

}
