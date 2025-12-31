package com.example.buttonabtest.domain;

import lombok.Getter;

/**
 * 지표를 위한 metric class.
 * 학습 로직과 통계를 분리시킴.
 */
@Getter
public class MetricState {
    private int impressions;
    private int clicks;
    private double cumulativeRegret;

    public void recordImpression(){
        impressions++;
    }

    public void recordClick(boolean clicked){
        if(clicked) clicks++;
    }

    public double getCtr(){
        if(impressions ==0) return 0.0;
        return(double) clicks/impressions;
    }

    public void addRegret(double regret){
        cumulativeRegret += regret;
    }

    public double getCumulativeRegret() {
        return cumulativeRegret;
    }
}
