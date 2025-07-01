package com.ecommerce.service;

import com.ecommerce.bean.Client;
import org.json.JSONObject;

import java.util.List;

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
    void addClient(JSONObject client);

    JSONObject getAllClients();

    /**
     * Method user to update client in database
     * @param client
     */
    void updateClient(JSONObject client);

    /**
     * Method user to delete client in database
     * @param clientId
     */
    void deleteClient(int clientId);

    boolean isClientExists(int clientId,String password);

}
