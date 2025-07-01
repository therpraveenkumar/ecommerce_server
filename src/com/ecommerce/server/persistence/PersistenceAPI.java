package com.ecommerce.server.persistence;

import com.adventnet.persistence.Persistence;
import com.adventnet.persistence.ReadOnlyPersistence;

import java.sql.Connection;
import java.sql.SQLException;

public interface PersistenceAPI {
    public Persistence getPersistence();

    public ReadOnlyPersistence getReadOnlyPersistence();

    public Connection getConnection() throws SQLException;

    public Connection getReadOnlyConnection() throws Exception;
}
