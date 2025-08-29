/**
 * @author praveenkumar raja
 * @version 1.0
 * @since 2025-05-22
 */
package com.ecommerce.dao;

import com.adventnet.ds.query.*;
import com.adventnet.persistence.*;
import com.as.ecommerce.logging.LoggerHandler;
import com.ecommerce.bean.Client;
import com.ecommerce.server.persistence.PersistenceAPIImpl;
import com.ecommerce.tables.CLIENT;
import com.me.as.framework.server.factory.ASApiFactoryProvider;
import org.json.JSONArray;
import org.json.JSONObject;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ClientDaoImple {


    private final Logger logger = LoggerHandler.getECommerceLogger();
    private Persistence persistence;
    // This class will implement methods to interact with the database for client-related operations.
    private ClientDaoImple() {
        // Private constructor to prevent instantiation.
    }
    /**
     * <p>Method to get an instance of ClientDaoImple.</p>
     * */
    public static ClientDaoImple getInstance() {
        return new ClientDaoImple();
    }

    /**
     * <p>Method to add a client to the database.</p>
     * @param client The client object to be added.
     */
    public boolean addClient(Client client) {
        logger.log(Level.INFO, "Adding client to the database: {0}", client);
        try {
            DataObject dataObject = DataAccess.constructDataObject();
            Row row = new Row(CLIENT.TABLE_NAME);
            row.set(CLIENT.NAME, client.getName());
            row.set(CLIENT.PASSWORD, client.getPassword()); // Assuming password is already hashed
            row.set(CLIENT.EMAIL, client.getEmail());
            row.set(CLIENT.PHONE_NUMBER, client.getPhone());
            row.set(CLIENT.ADDRESS, client.getAddress());
            row.set(CLIENT.CITY, client.getCity());
            row.set(CLIENT.STATE, client.getState());
            row.set(CLIENT.COUNTRY, client.getCountry());
            row.set(CLIENT.ZIP, client.getZip());
            LocalDateTime nowLocal = LocalDateTime.now(ZoneId.of("UTC")); // Good for readable format
            row.set(CLIENT.CREATED_TIME, nowLocal.toString());
            row.set(CLIENT.CLIENT_TYPE, client.getClientType()); // Uncomment if client type is needed
            if(client.getProfileImagePath() != null && !client.getProfileImagePath().isEmpty())
                row.set(CLIENT.PROFILE_PIC_PATH, client.getProfileImagePath());
            dataObject.addRow(row);

            // Insert the row into the database.
            PersistenceAPIImpl.getInstance().getPersistence().add(dataObject);
            logger.log(Level.INFO, "Client added successfully");
            return true;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error while adding client to the database", e);
        }
        return false;
    }

    private void updateProfilePicture(Criteria criteria, Client client) {
        UpdateQuery updateQuery = new UpdateQueryImpl(CLIENT.TABLE_NAME);
        updateQuery.setCriteria(criteria);
        updateQuery.setUpdateColumn(CLIENT.PROFILE_PIC_PATH, client.getProfileImagePath());
        try {
            PersistenceAPIImpl.getInstance().getPersistence().update(updateQuery);
            logger.log(Level.INFO, "Profile picture updated successfully for client email: {0}", client.getEmail());
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error while updating profile picture for client email: " + client.getEmail(), e);
        }
    }

    public void removeProfilePicturePath(Client client){
        Criteria criteria  = new Criteria(new Column(CLIENT.TABLE_NAME, CLIENT.CLIENT_ID), client.getId(), QueryConstants.EQUAL);
        client.setProfileImagePath(null);
        updateProfilePicture(criteria, client);
    }

    public void updateProfilePicture(Client client) {
        Criteria criteria = new Criteria(new Column(CLIENT.TABLE_NAME, CLIENT.EMAIL), client.getEmail(), QueryConstants.EQUAL);
        if (client.getProfileImagePath() != null && !client.getProfileImagePath().isEmpty()) {
            updateProfilePicture(criteria, client);
            logger.log(Level.INFO, "Profile picture updated for client email: {0}", client.getEmail());
        }
    }

    private DataObject getClientDataObject(Criteria criteria) {
        SelectQuery selectQuery = new SelectQueryImpl(Table.getTable(CLIENT.TABLE_NAME));

        if (criteria != null) {
            selectQuery.setCriteria(criteria);
        }
        Column selCol = Column.getColumn(CLIENT.TABLE_NAME,"*"); //No I18N
        selectQuery.addSelectColumn(selCol);
        persistence = PersistenceAPIImpl.getInstance().getPersistence();
        try {
            return persistence.get(selectQuery);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error while fetching client data object", e);
            return null;
        }
    }

    /**
     * <p>Method to get a list of all clients.</p>
     * @return List<Client>
     */
    public JSONArray getClients() {
        DataObject dataObject = getClientDataObject(null);
        return convertDataObjectToJson(dataObject);
    }

    /**
     * <p>Method to verify a client by email and password.</p>
     * @param client The client object containing email and password.
     * @return JSONObject
     */
    public JSONArray verifyClient(Client client){
        Criteria criteria = new Criteria(new Column(CLIENT.TABLE_NAME, CLIENT.EMAIL),client.getEmail(), QueryConstants.EQUAL);
        criteria = criteria.and(new Criteria(new Column(CLIENT.TABLE_NAME, CLIENT.PASSWORD), client.getPassword(), QueryConstants.EQUAL));

        DataObject dataObject = getClientDataObject(criteria);
        return convertDataObjectToJson(dataObject);
    }

    /**
     * <p>Method to get a client by ID.</p>
     * @param client The client object containing the ID to search for.
     * @return JSONObject
     */
    public JSONArray getClientById(Client client) {
            Criteria criteria = new Criteria(new Column(CLIENT.TABLE_NAME, CLIENT.CLIENT_ID), client.getId(), QueryConstants.EQUAL);
            DataObject dataObject = getClientDataObject(criteria);
            return convertDataObjectToJson(dataObject);
    }

    /**
     * <p>Method to get a client by email.</p>
     * @param client The client object containing the email to search for.
     * @return JSONObject
     */
    public JSONArray getClientByEmail(Client client) {
        Criteria criteria = new Criteria(new Column(CLIENT.TABLE_NAME, CLIENT.EMAIL), client.getEmail(), QueryConstants.EQUAL);
        DataObject dataObject = getClientDataObject(criteria);
        return convertDataObjectToJson(dataObject);
    }

    /**
     * <p>Method to delete a client.</p>
     * @param client The client object to be deleted.
     * @return boolean
     */
    public boolean deleteClient(Client client){
        DeleteQuery deleteQuery = new DeleteQueryImpl(CLIENT.TABLE_NAME);
        Criteria criteria = new Criteria(new Column(CLIENT.TABLE_NAME, CLIENT.CLIENT_ID), client.getId(), QueryConstants.EQUAL);
        deleteQuery.setCriteria(criteria);
        try {
            PersistenceAPIImpl.getInstance().getPersistence().delete(deleteQuery);
            logger.log(Level.INFO, "Client with ID: {0} deleted successfully", client.getId());
            return true;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error while deleting client with ID: " + client.getId(), e);
        }
        return false;
    }

    /**
     * <p>Method to update a client.</p>
     * @param client The client object to be updated.
     */
    public void updateClient(Client client) {
        UpdateQuery updateQuery = new UpdateQueryImpl(CLIENT.TABLE_NAME);
        Criteria criteria = new Criteria(new Column(CLIENT.TABLE_NAME, CLIENT.CLIENT_ID), client.getId(), QueryConstants.EQUAL);
        updateQuery.setCriteria(criteria);
        updateQuery.setUpdateColumn(CLIENT.NAME, client.getName());
        updateQuery.setUpdateColumn(CLIENT.EMAIL, client.getEmail());
        updateQuery.setUpdateColumn(CLIENT.PHONE_NUMBER, client.getPhone());
        updateQuery.setUpdateColumn(CLIENT.ADDRESS, client.getAddress());
        updateQuery.setUpdateColumn(CLIENT.CITY, client.getCity());
        updateQuery.setUpdateColumn(CLIENT.STATE, client.getState());
        updateQuery.setUpdateColumn(CLIENT.COUNTRY, client.getCountry());
        updateQuery.setUpdateColumn(CLIENT.ZIP, client.getZip());
        LocalDateTime nowLocal = LocalDateTime.now(ZoneId.of("UTC")); // Good for readable format
        updateQuery.setUpdateColumn(CLIENT.UPDATED_TIME, nowLocal.toString());
        updateQuery.setUpdateColumn(CLIENT.CLIENT_TYPE, client.getClientType()); // Assuming client type is a String or an int
        try {
            PersistenceAPIImpl.getInstance().getPersistence().update(updateQuery);
            logger.log(Level.INFO, "Client with ID: {0} updated successfully", client.getId());
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error while updating client with ID: " + client.getId(), e);
        }
    }

    private JSONArray convertDataObjectToJson(DataObject dataObject) {
        JSONArray jsonObject = new JSONArray();
        try{

            if (dataObject != null && !dataObject.isEmpty()) {
                Iterator rows = dataObject.getRows(CLIENT.TABLE_NAME);
                while (rows.hasNext()) {
                    Row row = (Row) rows.next();
                    JSONObject clientJson = new JSONObject();
                    clientJson.put(CLIENT.CLIENT_ID, row.get(CLIENT.CLIENT_ID));
                    clientJson.put(CLIENT.NAME, row.get(CLIENT.NAME));
                    clientJson.put(CLIENT.EMAIL, row.get(CLIENT.EMAIL));
                    clientJson.put(CLIENT.PHONE_NUMBER, row.get(CLIENT.PHONE_NUMBER));
                    clientJson.put(CLIENT.ADDRESS, row.get(CLIENT.ADDRESS));
                    clientJson.put(CLIENT.CITY, row.get(CLIENT.CITY));
                    clientJson.put(CLIENT.STATE, row.get(CLIENT.STATE));
                    clientJson.put(CLIENT.COUNTRY, row.get(CLIENT.COUNTRY));
                    clientJson.put(CLIENT.ZIP, row.get(CLIENT.ZIP));
                    clientJson.put(CLIENT.CREATED_TIME, row.get(CLIENT.CREATED_TIME));
                    clientJson.put(CLIENT.UPDATED_TIME, row.get(CLIENT.UPDATED_TIME));
                    clientJson.put(CLIENT.CLIENT_TYPE, row.get(CLIENT.CLIENT_TYPE));
                    if(row.get(CLIENT.PROFILE_PIC_PATH)!=null)
                        clientJson.put(CLIENT.PROFILE_PIC_PATH, row.get(CLIENT.PROFILE_PIC_PATH));
                    jsonObject.put(clientJson);
                }
            }

        }catch (Exception e) {
            logger.log(Level.SEVERE, "Error in  convertDataObjectToJson method ", e);
        }
        return jsonObject;
    }
}
