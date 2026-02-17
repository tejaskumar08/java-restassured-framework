
package com.example.api.model.request;

public class OfferRequest {
    private String userId;
    private String category;

    public OfferRequest() {}

    public OfferRequest(String userId, String category) {
        this.userId = userId;
        this.category = category;
    }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}
