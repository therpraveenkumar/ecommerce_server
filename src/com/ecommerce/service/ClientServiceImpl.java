/**
 * @author praveenkumar raja
 */

package com.ecommerce.service;

import com.adventnet.persistence.DataObject;
import com.as.ecommerce.logging.LoggerHandler;
import com.ecommerce.bean.Client;
import com.ecommerce.dao.ClientDaoImple;
import com.ecommerce.service.asset.AssetHandler;
import com.ecommerce.tables.CLIENT;
import com.ecommerce.util.Hash;
import org.json.JSONArray;
import org.json.JSONObject;

import javax.servlet.http.Part;
import java.util.logging.Level;
import java.util.logging.Logger;

import static com.ecommerce.dao.ClientDaoImple.convertDataObjectToJson;

public class ClientServiceImpl {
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
        DataObject clientData = addClient(clientJson);
        JSONObject clientAddedJson = convertDataObjectToJson(clientData).getJSONObject(0);
        if (clientData!=null && !clientData.isEmpty() ) {
            Client client = new Client();
            if(file!=null){
                String uploadedPath = AssetHandler.uploadProfilePicture(file);
                client.setProfileImagePath(uploadedPath);
                client.setEmail(clientJson.getString(CLIENT.EMAIL));
                ClientDaoImple.getInstance().updateProfilePicture(client);
            }
            client.setId(clientAddedJson.getLong(CLIENT.CLIENT_ID));
            JSONObject ss =  ClientDaoImple.getInstance().getClientById(client).getJSONObject(0);
            logger.info("Client added successfully with ID: " + ss.toString());
            return ss;
        }
        logger.info("---- ADD CLIENT WORK FLOW ENDED ----");
        return new JSONObject().put("status", "failure").put("message", "Error while adding client");
    }

    public JSONObject updateClientWorkflow(JSONObject clientJson, Part file) {
        logger.info("---- UPDATE CLIENT WORK FLOW STARTED ----");
        updateClient(clientJson);
        Client client = new Client();
        if(file!=null){
            String uploadedPath = AssetHandler.uploadProfilePicture(file);
            client.setProfileImagePath(uploadedPath);
            client.setEmail(clientJson.getString(CLIENT.EMAIL));
            ClientDaoImple.getInstance().updateProfilePicture(client);
        }
        client.setId(clientJson.getLong(CLIENT.CLIENT_ID));
        JSONObject ss =  ClientDaoImple.getInstance().getClientById(client).getJSONObject(0);
        logger.info("Client updated successfully with ID: " + ss.toString());
        logger.info("---- UPDATE CLIENT WORK FLOW ENDED ----");
        return ss;
    }

    /**
     * Method to add a new client
     *
     * @param client JSONObject containing client details
     * @return JSONArray containing the result of the operation
     */
    public DataObject addClient(JSONObject client) {
        ClientDaoImple dao = ClientDaoImple.getInstance();
        Client clientObj = getClientFromJson(client);
        try {
            String hashedPassword = Hash.hashPassword(clientObj.getPassword());
            clientObj.setPassword(hashedPassword);
            return dao.addClient(clientObj); // Assuming addClient method in ClientDaoImpl handles the insertion logic

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Method to get all clients
     *
     * @return JSONArray containing all clients
     */
    public JSONArray getAllClients() {
        ClientDaoImple dao = ClientDaoImple.getInstance();
        return dao.getClients();
    }

    /**
     * Helper method to convert Client object to JSONObject
     *
     * @param client Client object containing client details
     * @return JSONObject representation of the Client object
     */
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

    /**
     * Helper method to convert JSONObject to Client object
     *
     * @param clientJson JSONObject containing client details
     * @return Client object
     */
    private static Client getClientFromJson(JSONObject clientJson) {
        try {
            Client client = new Client();
            logger.info("Parsing client JSON");
            String id = clientJson.optString(CLIENT.CLIENT_ID, null);
            String password = clientJson.optString(CLIENT.PASSWORD, null);
            client.setName(clientJson.getString(CLIENT.NAME));
            if (id != null)
                client.setId(Long.parseLong(id));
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

    /**
     * Method to update a client
     *
     * @param client JSONObject containing client details to be updated
     */
    public void updateClient(JSONObject client) {
        ClientDaoImple dao = ClientDaoImple.getInstance();
        Client clientObj = getClientFromJson(client);
        if (clientObj != null) {
            try {
                dao.updateClient(clientObj); // Assuming updateClient method in ClientDaoImpl handles the update logic
                logger.info("Client with ID: " + clientObj.getId() + " has been updated.");
            } catch (Exception e) {
                logger.severe("Error updating client with ID: " + clientObj.getId() + " - " + e.getMessage());
            }
        } else {
            logger.warning("Client object is null, cannot update.");
        }
    }

    public void deleteClient(Long clientId) {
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

    /**
     * Method to handle client login workflow
     *
     * @param data JSONObject containing login credentials (email and password)
     * @return JSONObject containing login status and client details if successful
     */
    public JSONObject loginWorkFlow(JSONObject data) {
        Client client = new Client();
        try{

            client.setEmail(data.get("email").toString());
            String hashedPassword = Hash.hashPassword(data.get("password").toString());
            client.setPassword(hashedPassword);
            logger.log(Level.INFO, "Attempting login for email: {0}", client.getPassword());
            logger.log(Level.INFO, "Hashed password: {0}", hashedPassword);
            JSONArray clientData = ClientDaoImple.getInstance().verifyClient(client);
            if (clientData.length() > 0) {
                logger.log(Level.INFO, "login is successful");
                JSONObject clientJson = clientData.getJSONObject(0);
                clientJson.put("status", "success").put("message", "login is success!");
                return clientJson;
            }

        }catch (Exception e){
            logger.log(Level.SEVERE, "Exception during login: " + e.getMessage());
        }
        return new JSONObject().put("status", "failure").put("message", "An error occurred during login");
    }

    /**
     * Method to get a client by ID
     *
     * @param clientId ID of the client to retrieve
     * @return JSONObject containing client details
     */
    public JSONArray getClientById(Long clientId) {
        Client client = new Client();
        client.setId(clientId);
        return ClientDaoImple.getInstance().getClientById(client);
    }

}
