package com.ecommerce.bean;

public class StoreBranch {
    /**
     * @author praveenkumar raja
     * @version 1.0
     * @since 2025-05-22
     * */
    private int branchId;
    private int clientId;
    private String branchName;
    private String description;
    private String branchCreatedAt;
    private String branchUpdatedAt;

    /**
     * Method user to getBranchId
     * @return branchId
     * */
    public int getBranchId() {
        return branchId;
    }

    /**
     * Method user to setBranchId
     * @Param branchId
     * */
    public void setBranchId(int branchId) {
        if (branchId < 0) {
            throw new IllegalArgumentException("Branch ID cannot be negative");
        }
        this.branchId = branchId;
    }

    /**
     * Method user to getBranchName
     * @return branchName
     * */
    public String getBranchName() {
        return branchName;
    }

    /**
     * Method user to getClientId
     * @return clientId
     * */
    public int getClientId() {
        return clientId;
    }

    /**
     * Method user to setClientId
     * @Param clientId
     * */
    public void setClientId(int clientId) {
        if (clientId < 0) {
            throw new IllegalArgumentException("Client ID cannot be negative");
        }
        this.clientId = clientId;
    }

    /**
     * Method user to setBranchName
     * @Param branchName
     * */
    public void setBranchName(String branchName) {
        if (branchName == null || branchName.isEmpty()) {
            throw new IllegalArgumentException("Branch name cannot be null or empty");
        }
        this.branchName = branchName;
    }

    /**
     * Method user to getDescription
     * @return description
     * */
    public String getDescription() {
        return description;
    }

    /**
     * Method user to setDescription
     * @Param description
     * */
    public void setDescription(String description) {
        if (description == null || description.isEmpty()) {
            throw new IllegalArgumentException("Description cannot be null or empty");
        }
        this.description = description;
    }

    /**
     * Method user to getBranchCreatedAt
     * @return branchCreatedAt
     * */
    public String getBranchCreatedAt() {
        return branchCreatedAt;
    }

    /**
     * Method user to setBranchCreatedAt
     * @Param branchCreatedAt
     * */
    public void setBranchCreatedAt(String branchCreatedAt) {
        if (branchCreatedAt == null || branchCreatedAt.isEmpty()) {
            throw new IllegalArgumentException("Branch created date cannot be null or empty");
        }
        this.branchCreatedAt = branchCreatedAt;
    }

    /**
     * Method user to getBranchUpdatedAt
     * @return branchUpdatedAt
     * */
    public String getBranchUpdatedAt() {
        return branchUpdatedAt;
    }

    /**
     * Method user to setBranchUpdatedAt
     * @Param branchUpdatedAt
     * */
    public void setBranchUpdatedAt(String branchUpdatedAt) {
        if (branchUpdatedAt == null || branchUpdatedAt.isEmpty()) {
            throw new IllegalArgumentException("Branch updated date cannot be null or empty");
        }
        this.branchUpdatedAt = branchUpdatedAt;
    }
}
