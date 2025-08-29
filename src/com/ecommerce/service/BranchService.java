package com.ecommerce.service;


import com.as.ecommerce.logging.LoggerHandler;
import com.ecommerce.bean.StoreBranch;
import com.ecommerce.dao.BranchDao;
import org.json.JSONArray;
import org.json.JSONObject;

public class BranchService {
    private static final java.util.logging.Logger logger = LoggerHandler.getECommerceLogger();
    private BranchService() {
        // Private constructor to prevent instantiation
    }

    /**
     * Method to get an instance of BranchService.
     * @return BranchService instance
     */
    public static BranchService getInstance() {
        return new BranchService();
    }

    public JSONObject addBranch(JSONObject branchData) {
        StoreBranch branch = convertJsonToBranch(branchData);
        boolean isAdded = BranchDao.getInstance().addBranch(branch);
        if(isAdded) {
            logger.info("Branch added successfully: " + branch.getBranchName());
            return new JSONObject().put("status", "success").put("message", "Branch added successfully");
        } else {
            logger.warning("Failed to add branch: " + branch.getBranchName());
            return new JSONObject().put("status", "error").put("message", "Failed to add branch");
        }
    }

    public JSONObject updateBranch(JSONObject branchData) {
        StoreBranch branch = convertJsonToBranch(branchData);
        boolean isUpdated = BranchDao.getInstance().updateBranch(branch);
        if(isUpdated){
            logger.info("Branch updated successfully: " + branch.getBranchName());
            return new JSONObject().put("status", "success").put("message", "Branch updated successfully");
        } else {
            logger.warning("Failed to update branch: " + branch.getBranchName());
            return new JSONObject().put("status", "error").put("message", "Failed to update branch");
        }
    }

    public JSONArray getAllBranches() {
        return BranchDao.getInstance().getAllBranches();
    }

    public JSONArray getBranchById(int branchId) {
        StoreBranch branch = new StoreBranch();
        branch.setBranchId(branchId);
        return BranchDao.getInstance().getBranchById(branch);
    }

    public JSONArray getBranchByClientId(int clientId) {
        StoreBranch branch = new StoreBranch();
        branch.setClientId(clientId);
        return BranchDao.getInstance().getBranchByClientId(branch);
    }

    public void deleteBranchById(int branchId) {
        StoreBranch branch = new StoreBranch();
        branch.setBranchId(branchId);
        BranchDao.getInstance().deleteBranchById(branch);;
        logger.info("Branch deleted successfully" );
    }

    public void deleteBranchByClientId(JSONObject branchData) {
        boolean isAdded = BranchDao.getInstance().deleteBranchById(convertJsonToBranch(branchData));
        if (!isAdded) {
            logger.warning("Branch with ID " + branchData.getString("client_id") + " not found");
        }else if (branchData.getString("id").isEmpty()) {
            logger.warning("Branch ID is empty, cannot delete branch");
        }else{
            logger.info("Branch with ID " + branchData.getString("client_id") + " deleted successfully");
        }


    }

    public static StoreBranch convertJsonToBranch(JSONObject branchData) {
        StoreBranch branch = new StoreBranch();
        branch.setBranchName(branchData.getString("name"));
        String createdAt = branchData.optString("createdAt", null);
        String updatedAt = branchData.optString("updatedAt", null);
        if(createdAt !=null)
            branch.setBranchCreatedAt(createdAt);
        if(updatedAt != null)
            branch.setBranchUpdatedAt(updatedAt);
        branch.setDescription(branchData.getString("description"));
        branch.setClientId(branchData.getInt("client_id")); // Use optInt to avoid exception if key is missing
        int branchId = branchData.optInt("branchId", -1);
        if (branchId != -1) {
            branch.setBranchId(branchId);
        }
        return branch;
    }

}
