/**
 * @author praveenkumar raja
 * @version 1.0
 * @since 2025-05-22
 */
package com.ecommerce.dao;

import com.adventnet.ds.query.*;
import com.adventnet.persistence.DataAccess;
import com.adventnet.persistence.DataObject;
import com.adventnet.persistence.Row;
import com.ecommerce.bean.Client;
import com.ecommerce.tables.CLIENT;
import com.me.as.framework.server.factory.ASApiFactoryProvider;
import org.json.JSONObject;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ClientDaoImple {


    private final Logger logger = Logger.getLogger("ECommerce");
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
    public void addClient(Client client) {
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
            dataObject.addRow(row);

            // Insert the row into the database.
            ASApiFactoryProvider.getPersistenceAPIAPI().getPersistence().add(dataObject);
            logger.log(Level.INFO, "Client added successfully");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error while adding client to the database", e);
        }
    }

    /**
     * <p>Method to get a list of all clients.</p>
     * @return List<Client>
     */
    public List<Client> getClients(Criteria criteria) {
        List<Client> clientList = new ArrayList<>();
        logger.log(Level.INFO, "Fetching clients from the database with criteria: {0}", criteria);

        SelectQuery selectQuery = new SelectQueryImpl(Table.getTable(CLIENT.TABLE_NAME));

        if (criteria != null) {
            selectQuery.setCriteria(criteria);
        }

        Column selCol = Column.getColumn(CLIENT.TABLE_NAME,"*"); //No I18N
        selectQuery.addSelectColumn(selCol);
        JSONObject clientJson = new JSONObject();
        try {
            DataObject clientDO = ASApiFactoryProvider.getPersistenceAPIAPI().getPersistence().get(selectQuery);

            if(  !clientDO.isEmpty()) {
                // Iterate through the rows of the DataObject to populate the clientList.
                Iterator clientRows = clientDO.getRows(CLIENT.TABLE_NAME);
                while (clientRows.hasNext()) {
                    Row row = (Row) clientRows.next();
                    Client client = new Client();
                    client.setId(Integer.parseInt(row.get(CLIENT.CLIENT_ID_INDEX).toString()));
                    client.setName((String) row.get(CLIENT.NAME_INDEX));
                    client.setEmail((String) row.get(CLIENT.EMAIL_INDEX));
                    client.setPhone((String) row.get(CLIENT.PHONE_NUMBER_INDEX));
                    client.setAddress((String) row.get(CLIENT.ADDRESS_INDEX));
                    client.setCity((String) row.get(CLIENT.CITY_INDEX));
                    client.setState((String) row.get(CLIENT.STATE_INDEX));
                    client.setCountry((String) row.get(CLIENT.COUNTRY_INDEX));
                    client.setZip((String) row.get(CLIENT.ZIP_INDEX));
                    client.setCreatedAt((String) row.get(CLIENT.CREATED_TIME_INDEX));
                    client.setUpdatedAt( (String) row.get(CLIENT.UPDATED_TIME_INDEX));
                    client.setClientType(Integer.parseInt(row.get(CLIENT.CLIENT_TYPE_INDEX).toString()));
                    clientList.add(client);
                }
            }
            else {
                clientJson.put("status", "error");
                clientJson.put("message", "No clients found");
                logger.log(Level.WARNING, "No clients found in the database.");
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error while fetching clients from the database", e);
        }
        return clientList;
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
            ASApiFactoryProvider.getPersistenceAPIAPI().getPersistence().delete(deleteQuery);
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
            ASApiFactoryProvider.getPersistenceAPIAPI().getPersistence().update(updateQuery);
            logger.log(Level.INFO, "Client with ID: {0} updated successfully", client.getId());
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error while updating client with ID: " + client.getId(), e);
        }
    }
}
