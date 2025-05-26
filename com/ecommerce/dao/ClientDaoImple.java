package com.ecommerce.dao;

import com.adventnet.ds.query.*;
import com.adventnet.persistence.DataObject;
import com.adventnet.persistence.Row;
import com.ecommerce.bean.Client;
import com.ecommerce.tables.CLIENT;
import com.me.as.framework.server.factory.ASApiFactoryProvider;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ClientDaoImple {
    /**
     * @author praveenkumar raja
     * @version 1.0
     * @since 2025-05-22
     */

    // This class will implement methods to interact with the database for client-related operations.

    /**
     * <p>Method to get an instance of ClientDaoImple.</p>
     * */
    public ClientDaoImple getInstance() {
        // Constructor can be used to initialize database connections if needed.
        return new ClientDaoImple();
    }

    /**
     * <p>Method to get a list of all clients.</p>
     * @return List<Client>
     */
    private List<Client> clients(Criteria criteria) {
        List<Client> clientList = new ArrayList<>();

        SelectQuery selectQuery = new SelectQueryImpl(Table.getTable(CLIENT.TABLE_NAME));

        if (criteria != null) {
            selectQuery.setCriteria(criteria);
        }

        Column selCol = Column.getColumn(null,"*"); //No I18N
        selectQuery.addSelectColumn(selCol);

        try {
            DataObject clientDO = ASApiFactoryProvider.getPersistenceAPIAPI().getPersistence().get(selectQuery);
            if( clientDO == null || clientDO.isEmpty()) {
               Iterator clientRows = clientDO.getRows(CLIENT.TABLE_NAME);
                while (clientRows.hasNext()) {
                    Row row = (Row) clientRows.next();
                    Client client = new Client();
                    client.setId((Integer) row.get(CLIENT.CLIENT_ID));
                    client.setName((String) row.get(CLIENT.NAME));
                    client.setEmail((String) row.get(CLIENT.EMAIL));
                    client.setPhone((String) row.get(CLIENT.PHONE_NUMBER));
                    client.setAddress((String) row.get(CLIENT.ADDRESS));
                    client.setCreatedAt((String) row.get(CLIENT.CREATED_TIME));
                    client.setUpdatedAt((String) row.get(CLIENT.UPDATED_TIME));

                    clientList.add(client);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return clientList;
    }

    /**
     * <p>Method to get a client by ID.</p>
     * @param id The ID of the client.
     * @return Client
     */
    private Client getClientById(int id) {
        Criteria criteria = new Criteria(new Column(CLIENT.TABLE_NAME, CLIENT.CLIENT_ID), id, QueryConstants.EQUAL);
        List<Client> clientList = clients(criteria);
        return clientList.isEmpty() ? null : clientList.get(0);
    }

    /**
     * <p>Method to delete a client.</p>
     * @param client The client object to be deleted.
     * @return boolean
     */
    private void deleteClient(Client client){
        DeleteQuery deleteQuery = new DeleteQueryImpl(CLIENT.TABLE_NAME);
        Criteria criteria = new Criteria(new Column(CLIENT.TABLE_NAME, CLIENT.CLIENT_ID), client.getId(), QueryConstants.EQUAL);
        deleteQuery.setCriteria(criteria);
        try {
            ASApiFactoryProvider.getPersistenceAPIAPI().getPersistence().delete(deleteQuery);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



}
