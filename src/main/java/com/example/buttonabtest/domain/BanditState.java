package com.example.buttonabtest.domain;


import lombok.Getter;

/**
 * 버튼별 학습 상태를 나타내는 클래스
 * 
 * nSelected : 사용자에게 버튼이 노출된 횟수
 * estimatedCtr : 클릭률 추정치
 */
@Getter
public class BanditState{
    private int nSelected;
    private double estimatedCtr; // Ctr 확률 계산

    public void update(int reward){
        nSelected++;
        estimatedCtr += (reward - estimatedCtr) / nSelected;
    }

    public void buttonExposure(){
        nSelected++;
    }
}