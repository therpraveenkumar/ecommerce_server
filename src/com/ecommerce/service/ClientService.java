package com.ecommerce.service;

import org.json.JSONArray;
import org.json.JSONObject;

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
    JSONObject addClient(JSONObject client);

    JSONArray getAllClients();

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

    JSONObject loginWorkFlow(JSONObject data);
}
