package com.example.buttonabtest.dto;

public record ButtonMetricDto(long buttonId, int impressions, int clicks, double ctr,
        double cumulativeRegret) {

}
