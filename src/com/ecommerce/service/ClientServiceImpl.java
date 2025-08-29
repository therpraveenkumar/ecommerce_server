/**
 * @author praveenkumar raja
 * @version 1.0
 * @since 2025-05-22
 */

package com.ecommerce.service;

import com.as.ecommerce.logging.LoggerHandler;
import com.ecommerce.bean.Client;
import com.ecommerce.dao.ClientDaoImple;
import com.ecommerce.service.asset.AssetHandler;
import com.ecommerce.tables.CLIENT;
import org.json.JSONArray;
import org.json.JSONObject;

import javax.servlet.http.Part;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ClientServiceImpl implements ClientService {
    private static final Logger logger = LoggerHandler.getECommerceLogger();

    /**
     * Singleton instance of ClientServiceImpl
     */
    private ClientServiceImpl() {
        // Private constructor to prevent instantiation
    }

    /**
     * Method to get the singleton instance of ClientServiceImpl
     *
     * @return ClientServiceImpl instance
     */
    public static ClientServiceImpl getInstance() {
        return new ClientServiceImpl();
    }

    public JSONObject addClientWorkflow(JSONObject clientJson, Part file) {
        logger.info("---- ADD CLIENT WORK FLOW STARTED ----");
        JSONObject clientData = addClient(clientJson);
        if (clientData.get("status").equals("success") && file!=null) {
            Client client = new Client();
            String uploadedPath = AssetHandler.uploadProfilePicture(file);
            client.setProfileImagePath(uploadedPath);
            client.setEmail(clientJson.getString(CLIENT.EMAIL));
            ClientDaoImple.getInstance().updateProfilePicture(client);
        }
        logger.info("---- ADD CLIENT WORK FLOW ENDED ----");
        return clientData;
    }


    @Override
    public JSONObject addClient(JSONObject client) {
        // Implementation for adding a client
        ClientDaoImple dao = ClientDaoImple.getInstance();
        Client clientObj = getClientFromJson(client);
        boolean isAdded = dao.addClient(clientObj); // Assuming addClient method in ClientDaoImple handles the insertion logic
        if (isAdded)
            return new JSONObject().put("status", "success").put("message", "user is added");
        return new JSONObject().put("status", "failure").put("message", "user is not added");
    }

    @Override
    public JSONArray getAllClients() {
        // Implementation for getting all clients
        ClientDaoImple dao = ClientDaoImple.getInstance();
        return dao.getClients();
    }

    private static JSONObject getJsonObject(Client client) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put(CLIENT.CLIENT_ID, client.getId());
        jsonObject.put(CLIENT.NAME, client.getName());
        jsonObject.put(CLIENT.EMAIL, client.getEmail());
        jsonObject.put(CLIENT.PHONE_NUMBER, client.getPhone());
        jsonObject.put(CLIENT.ADDRESS, client.getAddress());
        jsonObject.put(CLIENT.CITY, client.getCity());
        jsonObject.put(CLIENT.STATE, client.getState());
        jsonObject.put(CLIENT.ZIP, client.getZip());
        jsonObject.put(CLIENT.COUNTRY, client.getCountry());
        jsonObject.put(CLIENT.CREATED_TIME, client.getCreatedAt());
        jsonObject.put(CLIENT.UPDATED_TIME, client.getUpdatedAt() == null ? "Not Updated Yet" : client.getUpdatedAt());
        jsonObject.put(CLIENT.CLIENT_TYPE, client.getClientType() == 0 ? "Customer" : "Seller"); // Assuming clientType is a String or an int
        jsonObject.put(CLIENT.PROFILE_PIC_PATH, client.getProfileImagePath() != null ? client.getProfileImagePath() : "No Profile Picture");
        return jsonObject;
    }

    private static Client getClientFromJson(JSONObject clientJson) {
        try {
            Client client = new Client();
            logger.info("Parsing client JSON");
            String id = clientJson.optString(CLIENT.CLIENT_ID, null);
            String password = clientJson.optString(CLIENT.PASSWORD, null);
            client.setName(clientJson.getString(CLIENT.NAME));
            if (id != null)
                client.setId(Integer.parseInt(id));
            if (password != null && !password.isEmpty())
                client.setPassword(password);
            client.setEmail(clientJson.getString(CLIENT.EMAIL));
            client.setPhone(clientJson.getString(CLIENT.PHONE_NUMBER));
            client.setAddress(clientJson.getString(CLIENT.ADDRESS));
            client.setCity(clientJson.getString(CLIENT.CITY));
            client.setState(clientJson.getString(CLIENT.STATE));
            client.setZip(clientJson.getString(CLIENT.ZIP));
            client.setCountry(clientJson.getString(CLIENT.COUNTRY));
            client.setClientType(clientJson.getInt(CLIENT.CLIENT_TYPE)); // Assuming clientType is an int
            client.setProfileImagePath(clientJson.optString(CLIENT.PROFILE_PIC_PATH, null)); // Optional field
            return client;
        } catch (Exception e) {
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
        try {
            Client client = new Client();
            client.setId(clientId);
            JSONObject existingClient = ClientDaoImple.getInstance().getClientById(client).getJSONObject(0);
            if (existingClient.has(CLIENT.PROFILE_PIC_PATH)) {
                AssetHandler.deleteProfilePicture(existingClient.getString(CLIENT.PROFILE_PIC_PATH));
                logger.info("Profile picture deleted for client ID: " + clientId);
            }
            ClientDaoImple.getInstance().deleteClient(client);
            logger.info("Client with ID: " + clientId + " has been deleted.");
        } catch (Exception e) {
            logger.severe("Error deleting client with ID: " + clientId + " - " + e.getMessage());
        }
    }

    @Override
    public JSONObject loginWorkFlow(JSONObject data) {
        Client client = new Client();
        client.setEmail(data.get("email").toString());
        client.setPassword(data.get("password").toString());
        JSONArray clientData = ClientDaoImple.getInstance().verifyClient(client);
        if (clientData.length() < 1) {
            logger.log(Level.WARNING, "login failure with credential: " + data);
            return new JSONObject().put("status", "failure").put("message", "not a valid credential. Please try again");
        }
        logger.log(Level.INFO, "login is successful");
        JSONObject clientJson = clientData.getJSONObject(0);
        clientJson.put("status", "success").put("message", "login is success!");
        return clientJson;
    }

    /**
     * Method to get a client by ID
     *
     * @param clientId ID of the client to retrieve
     * @return JSONObject containing client details
     */
    public JSONArray getClientById(int clientId) {
        // Implementation to get a client by ID
        Client client = new Client();
        client.setId(clientId);
        return ClientDaoImple.getInstance().getClientById(client);
    }

}
