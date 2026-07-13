package com.priyanka.urlshortener.dto;

import java.util.List;

public class DashboardResponse {

    private long totalUrls;
    private long totalClicks;
    private long activeUrls;
    private List<UrlDetailsResponse> recentUrls;


    public DashboardResponse(
            long totalUrls,
            long totalClicks,
            long activeUrls,
            List<UrlDetailsResponse> recentUrls
    ) {
        this.totalUrls = totalUrls;
        this.totalClicks = totalClicks;
        this.activeUrls = activeUrls;
        this.recentUrls = recentUrls;
    }


    public long getTotalUrls() {
        return totalUrls;
    }


    public long getTotalClicks() {
        return totalClicks;
    }


    public long getActiveUrls() {
        return activeUrls;
    }


    public List<UrlDetailsResponse> getRecentUrls() {
        return recentUrls;
    }
}