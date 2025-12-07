package com.example.wings1.dto;

public class BiddingRequestDTO {
    private int biddingId;
    private Double bidAmount;
    private Double yearsToComplete;

    // getters and setters
    public int getBiddingId() { return biddingId; }
    public void setBiddingId(int biddingId) { this.biddingId = biddingId; }

    public Double getBidAmount() { return bidAmount; }
    public void setBidAmount(Double bidAmount) { this.bidAmount = bidAmount; }

    public Double getYearsToComplete() { return yearsToComplete; }
    public void setYearsToComplete(Double yearsToComplete) { this.yearsToComplete = yearsToComplete; }
}
