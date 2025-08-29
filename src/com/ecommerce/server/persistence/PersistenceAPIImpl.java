package com.ecommerce.server.persistence;

import com.adventnet.db.api.RelationalAPI;
import com.adventnet.mfw.bean.BeanUtil;
import com.adventnet.persistence.Persistence;
import com.adventnet.persistence.ReadOnlyPersistence;
import com.as.ecommerce.logging.LoggerHandler;
import com.me.as.framework.server.persistence.ASPersistenceConstants;
import com.me.as.onpremise.server.persistence.ASPersistenceAPIOnPremiseImpl;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PersistenceAPIImpl implements PersistenceAPI {
    private static final Logger LOGGER = LoggerHandler.getECommerceLogger();

    public static PersistenceAPI getInstance() {
        return new PersistenceAPIImpl();
    }

    @Override
    public Persistence getPersistence() {
        Persistence persistence = null;
        try {
            persistence = (Persistence) BeanUtil.lookup(ASPersistenceConstants.ONPREMISE_PERSISTENCE_BEAN_NAME);
            return persistence;
        } catch (Exception ex) {
            LOGGER.log(Level.SEVERE, "Exception while looking up bean for on-premise Persistence..", ex);
            return null;
        }
    }

    @Override
    public ReadOnlyPersistence getReadOnlyPersistence() {
        ReadOnlyPersistence readOnlyPersistence = null;
        try {
            readOnlyPersistence = (ReadOnlyPersistence) BeanUtil.lookup("ReadOnlyPersistence");
            return readOnlyPersistence;
        } catch (Exception ex) {
            LOGGER.log(Level.SEVERE, "Exception while looking up bean for on-premise ReadOnlyPersistence.. ", ex);
            return null;
        }
    }

    @Override
    public Connection getConnection() throws SQLException {
        return RelationalAPI.getInstance().getConnection();
    }

    @Override
    public Connection getReadOnlyConnection() throws Exception {
        try{
            return getConnection();
        }
        catch (Exception e){
            LOGGER.log(Level.SEVERE, "Exception while looking up bean for on-premise ReadOnlyConnection..", e);
            throw e;
        }
    }
}
