package com.ecommerce.bean;

public class Review {
    /**
     * @author praveenkumar raja
     * @version 1.0
     * @since 2025-05-22
     * */

    private int reviewId;
    private int productId;
    private int clientId;
    private int rating; // Rating out of 5
    private String comment;
    private String createdAt;
    private String updatedAt;

    /**
     * Method user to getCommentId
     * @return commentId
     * */
    public int getReviewId() {
        return reviewId;
    }

    /**
     * Method user to setCommentId
     * @Param reviewId
     * */
    public void setReivewId(int reviewId) {
        if (reviewId < 0) {
            throw new IllegalArgumentException("Comment ID cannot be negative");
        }
        this.reviewId = reviewId;
    }

    /***
     * Method user to getProductId
     * */
    public int getProductId() {
        return productId;
    }

    /**
     * Method user to setProductId
     * @param productId
     * */
    public void setProductId(int productId) {
        if (productId < 0) {
            throw new IllegalArgumentException("Product ID cannot be negative");
        }
        this.productId = productId;
    }

    /**
     * Method user to getRating
     * @return rating
     * */
    public int getRating() {
        return rating;
    }

    /**
     * Method user to setRating
     * @param rating
     * */
    public void setRating(int rating) {
        if (rating < 0 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 0 and 5");
        }
        this.rating = rating;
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
     * @param clientId
     * */
    public void setClientId(int clientId) {
        if (clientId < 0) {
            throw new IllegalArgumentException("Client ID cannot be negative");
        }
        this.clientId = clientId;
    }

    /**
     * Method user to getComment
     * @return comment
     * */
    public String getComment() {
        return comment;
    }

    /**
     * Method user to setComment
     * @param comment
     * */
    public void setComment(String comment) {
        if (comment == null || comment.isEmpty()) {
            throw new IllegalArgumentException("Comment cannot be null or empty");
        }
        this.comment = comment;
    }

    /**
     * Method user to getCreatedAt
     * @return createdAt
     * */
    public String getCreatedAt() {
        return createdAt;
    }

    /**
     * Method user to setCreatedAt
     * @param createdAt
     * */
    public void setCreatedAt(String createdAt) {
        if (createdAt == null || createdAt.isEmpty()) {
            throw new IllegalArgumentException("Created At cannot be null or empty");
        }
        this.createdAt = createdAt;
    }

    /**
     * Method user to getUpdatedAt
     * @return updatedAt
     * */
    public String getUpdatedAt() {
        return updatedAt;
    }

    /**
     * Method user to setUpdatedAt
     * @param updatedAt
     * */
    public void setUpdatedAt(String updatedAt) {
        if (updatedAt == null || updatedAt.isEmpty()) {
            throw new IllegalArgumentException("Updated At cannot be null or empty");
        }
        this.updatedAt = updatedAt;
    }

}
