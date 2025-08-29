package com.ecommerce.dao;

import com.adventnet.ds.query.*;
import com.adventnet.persistence.*;
import com.as.ecommerce.logging.LoggerHandler;
import com.ecommerce.bean.StoreBranch;
import com.ecommerce.server.persistence.PersistenceAPIImpl;
import com.ecommerce.tables.BRANCH;
import org.json.JSONArray;
import org.json.JSONObject;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Iterator;

public class BranchDao {
    private static final java.util.logging.Logger logger = LoggerHandler.getECommerceLogger();
    private BranchDao() {
        // Private constructor to prevent instantiation
    }

    /**
     * Method to get an instance of BranchDao.
     * @return BranchDao instance
     */
    public static BranchDao getInstance() {
        return new BranchDao();
    }

    public boolean addBranch(StoreBranch branch) {
        try {
            DataObject dataObject = DataAccess.constructDataObject();
            Row row = new Row(BRANCH.TABLE_NAME);
            row.set(BRANCH.CLIENT_ID, branch.getClientId());
            row.set(BRANCH.BRANCH_NAME, branch.getBranchName());
            row.set(BRANCH.DESCRIPTION, branch.getDescription());
            LocalDateTime nowLocal = LocalDateTime.now(ZoneId.of("UTC")); // Good for readable format
            row.set(BRANCH.CREATED_TIME, nowLocal.toString());
            dataObject.addRow(row);

            Persistence persistence = PersistenceAPIImpl.getInstance().getPersistence();
            persistence.add(dataObject);
        } catch (DataAccessException e) {
            logger.severe("Error while adding branch: " + e);
            return false;
        }
        return true;
    }

    private DataObject getBranchDataObject(Criteria criteria) {
        try {
            SelectQuery selectQuery = new SelectQueryImpl(Table.getTable(BRANCH.TABLE_NAME));
            Column column = Column.getColumn(BRANCH.TABLE_NAME, "*");
            selectQuery.addSelectColumn(column);
            if( criteria != null) {
                selectQuery.setCriteria(criteria);
            }
            Persistence persistence = PersistenceAPIImpl.getInstance().getPersistence();
            return persistence.get(selectQuery);
        } catch (DataAccessException e) {
            logger.severe("Error while fetching branch data: " + e);
        }
        return null;
    }

    public JSONArray getBranchById(StoreBranch branch) {
        Criteria criteria = new Criteria(Column.getColumn(BRANCH.TABLE_NAME, BRANCH.BRANCH_ID), branch.getBranchId(), QueryConstants.EQUAL);
        DataObject dataObject = getBranchDataObject(criteria);

       return convertDataObjectToJson(dataObject);
    }

    public JSONArray getBranchByClientId(StoreBranch branch) {
        Criteria criteria = new Criteria(Column.getColumn(BRANCH.TABLE_NAME, BRANCH.CLIENT_ID), branch.getClientId(), QueryConstants.EQUAL);
        DataObject dataObject = getBranchDataObject(criteria);

        return convertDataObjectToJson(dataObject);
    }

    public JSONArray getAllBranches() {
        DataObject dataObject = getBranchDataObject(null);
        return convertDataObjectToJson(dataObject);
    }


    public boolean updateBranch(StoreBranch branch) {
        try {
            Persistence persistence = PersistenceAPIImpl.getInstance().getPersistence();
            DataObject dataObject = persistence.get(BRANCH.TABLE_NAME, new Criteria(Column.getColumn(BRANCH.TABLE_NAME, BRANCH.BRANCH_ID), branch.getBranchId(), QueryConstants.EQUAL));
            if (dataObject.isEmpty()) {
                throw new RuntimeException("Branch not found with ID: " + branch.getBranchId());
            }
            Row row = dataObject.getRow(BRANCH.TABLE_NAME);
            row.set(BRANCH.BRANCH_NAME, branch.getBranchName());
            row.set(BRANCH.DESCRIPTION, branch.getDescription());
            row.set(BRANCH.UPDATED_TIME, LocalDateTime.now(ZoneId.of("UTC")).toString());
            persistence.update(dataObject);
        } catch (DataAccessException e) {
            logger.severe("Error while updating branch: " + e);
            return false;
        }
        return true;
    }

    private boolean deleteBranch(Criteria criteria, Join[] joins) {
        try {
            if( criteria == null) {
                throw new IllegalArgumentException("Criteria cannot be null");
            }
            Persistence persistence = PersistenceAPIImpl.getInstance().getPersistence();
            DataObject dataObject = persistence.get(BRANCH.TABLE_NAME, criteria);
            if (dataObject.isEmpty()) {
                return false; // Branch not found
            }
            DeleteQuery deleteQuery = new DeleteQueryImpl(BRANCH.TABLE_NAME);
            deleteQuery.setCriteria(criteria);
            persistence.delete(deleteQuery);
        } catch (DataAccessException e) {
            logger.severe( "Error while deleting branch "+e);
            return false;
        }
        return true;
    }

    public boolean deleteBranchById(StoreBranch branch) {
        Criteria criteria = new Criteria(Column.getColumn(BRANCH.TABLE_NAME, BRANCH.BRANCH_ID), branch.getBranchId(), QueryConstants.EQUAL);
        return deleteBranch(criteria, null);
    }

    public boolean deleteBranchByClientId(StoreBranch branch) {
        Criteria criteria = new Criteria(Column.getColumn(BRANCH.TABLE_NAME, BRANCH.CLIENT_ID), branch.getClientId(), QueryConstants.EQUAL);
        return deleteBranch(criteria, null);
    }

    public static JSONArray convertDataObjectToJson(DataObject dataObject) {
        JSONArray StoreJsonJSONArray = new JSONArray();
        if (dataObject != null && !dataObject.isEmpty()) {
            try {
                Iterator iterator = dataObject.getRows(BRANCH.TABLE_NAME);
                while (iterator.hasNext()) {
                    JSONObject jsonObject = new JSONObject();
                    Row row = (Row) iterator.next();
                    jsonObject.put("branchId", row.get(BRANCH.BRANCH_ID));
                    jsonObject.put("clientId", row.get(BRANCH.CLIENT_ID));
                    jsonObject.put("branchName", row.get(BRANCH.BRANCH_NAME));
                    jsonObject.put("description", row.get(BRANCH.DESCRIPTION));
                    jsonObject.put("createdTime", row.get(BRANCH.CREATED_TIME));
                    jsonObject.put("updatedTime", row.get(BRANCH.UPDATED_TIME));
                    StoreJsonJSONArray.put( jsonObject);
                }

            } catch (DataAccessException e) {
                logger.severe("Error while converting DataObject to JSON: " + e);
            }
        }
        return StoreJsonJSONArray;
    }
}
