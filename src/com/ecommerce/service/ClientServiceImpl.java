/**
 * @author praveenkumar raja
 * @version 1.0
 * @since 2025-05-22
 */

package com.ecommerce.service;

import com.adventnet.ds.query.Column;
import com.adventnet.ds.query.Criteria;
import com.adventnet.ds.query.QueryConstants;
import com.ecommerce.bean.Client;
import com.ecommerce.dao.ClientDaoImple;
import com.ecommerce.tables.CLIENT;
import com.google.gson.JsonObject;
import org.json.JSONObject;

import java.util.List;
import java.util.logging.Logger;

public class ClientServiceImpl implements ClientService {
    private static final Logger logger = Logger.getLogger("ECommerce");

    /** Singleton instance of ClientServiceImpl
     */
    private ClientServiceImpl() {
        // Private constructor to prevent instantiation
    }

    /**
     * Method to get the singleton instance of ClientServiceImpl
     * @return ClientServiceImpl instance
     */
    public static ClientServiceImpl getInstance() {
        return new ClientServiceImpl();
    }

    @Override
    public void addClient(JSONObject client) {
        // Implementation for adding a client
        ClientDaoImple dao = ClientDaoImple.getInstance();
        Client clientObj = getClientFromJson(client);
        dao.addClient(clientObj); // Assuming addClient method in ClientDaoImple handles the insertion logic
    }

    @Override
    public JSONObject getAllClients() {
        // Implementation for getting all clients
        ClientDaoImple dao = ClientDaoImple.getInstance();
        List<Client> clients = dao.getClients(null);
        if(clients != null && !clients.isEmpty()) {
            JSONObject clientJson = new JSONObject();

            for(Client client : clients) {
                logger.info("Processing client with ID: " + client.getId());
                JSONObject jsonObject = getJsonObject(client);
                clientJson.put(String.valueOf(client.getId()), jsonObject);
            }
            return clientJson;
        }else{
            logger.warning("No clients found in the database.");
            return new JSONObject().put("message", "No clients found");
        }
    }

    private static JSONObject getJsonObject(Client client) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("id", client.getId());
        jsonObject.put("name", client.getName());
        jsonObject.put("email", client.getEmail());
        jsonObject.put("phone", client.getPhone());
        jsonObject.put("address", client.getAddress());
        jsonObject.put("city", client.getCity());
        jsonObject.put("state", client.getState());
        jsonObject.put("zip", client.getZip());
        jsonObject.put("country", client.getCountry());
        jsonObject.put("createdAt", client.getCreatedAt());
        jsonObject.put("updatedAt", client.getUpdatedAt()==null ?  "Not Updated Yet" : client.getUpdatedAt());
        jsonObject.put("clientType", client.getClientType()==0?"Customer":"Seller"); // Assuming clientType is a String or an int
        return jsonObject;
    }

    private static Client getClientFromJson(JSONObject clientJson) {
        try{
            Client client = new Client();
            logger.info("Parsing client JSON: " );
            String id= clientJson.optString("id", null);
            String password = clientJson.optString("password", null);
            if(id != null) {
                client.setId(Integer.parseInt(id));
            }
            logger.info("Client ID: " + clientJson.toString());
            client.setName(clientJson.getString("name"));
            if (password != null && !password.isEmpty()) {
                client.setPassword(password); // Assuming password is already hashed
            } else {
                logger.warning("Password is missing or empty in the client JSON.");
            }
            client.setEmail(clientJson.getString("email"));
            client.setPhone(clientJson.getString("phone"));
            client.setAddress(clientJson.getString("address"));
            client.setCity(clientJson.getString("city"));
            client.setState(clientJson.getString("state"));
            client.setZip(clientJson.getString("zip"));
            client.setCountry(clientJson.getString("country"));
            client.setClientType(clientJson.getInt("clientType")); // Assuming clientType is a String or an int
            return client;
        }catch (Exception e) {
            logger.severe("Error parsing client JSON: " + e.getMessage());
            return null;
        }

    }

    @Override
    public void updateClient(JSONObject client) {
        // Implementation for updating a client
        ClientDaoImple dao = ClientDaoImple.getInstance();
        Client clientObj = getClientFromJson(client);
        if (clientObj != null) {
            try {
                dao.updateClient(clientObj); // Assuming updateClient method in ClientDaoImple handles the update logic
                logger.info("Client with ID: " + clientObj.getId() + " has been updated.");
            } catch (Exception e) {
                logger.severe("Error updating client with ID: " + clientObj.getId() + " - " + e.getMessage());
            }
        } else {
            logger.warning("Client object is null, cannot update.");
        }
    }

    @Override
    public void deleteClient(int clientId) {
        // Implementation for deleting a client
        try{
            Client client = new Client();
            client.setId(clientId);
            ClientDaoImple.getInstance().deleteClient(client);
            logger.info("Client with ID: " + clientId + " has been deleted.");
        }catch (Exception e) {
            logger.severe("Error deleting client with ID: " + clientId + " - " + e.getMessage());
        }

    }

    @Override
    public boolean isClientExists(int clientId, String password) {
        // Implementation to check if a client exists with the given ID and password
        Criteria criteria = new Criteria(new Column(CLIENT.TABLE_NAME, CLIENT.CLIENT_ID), clientId, QueryConstants.EQUAL);
        Criteria passwordCriteria = new Criteria(new Column(CLIENT.TABLE_NAME, CLIENT.PASSWORD), password, QueryConstants.EQUAL);
        return  !ClientDaoImple.getInstance().getClients(criteria.and(passwordCriteria)).isEmpty();
    }

    public JSONObject getClientById(int clientId) {
        // Implementation to get a client by ID
        List<Client> clients = ClientDaoImple.getInstance().getClients(new Criteria(new Column(CLIENT.TABLE_NAME, CLIENT.CLIENT_ID), clientId, QueryConstants.EQUAL));
        if (clients != null && !clients.isEmpty()) {
            return getJsonObject(clients.get(0));
        } else {
            logger.warning("No client found with ID: " + clientId);
            return new JSONObject().put("message", "No client found with the given ID");
        }
    }
}
