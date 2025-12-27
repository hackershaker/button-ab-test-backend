package com.example.buttonabtest.store;

import lombok.Getter;

/**
 * Button의 상태를 나타내는 클래스
 * 
 * impressions: 사용자에게 노출된 횟수
 * clicks: 사용자가 클릭한 횟수
 */
@Getter
public class ButtonStat {
    
    private int impressions = 0;
    private int clicks = 0;

    public void impression(){
        impressions++;
    }

    public void click(){
        clicks++;
    }

    /**
     * 클릭률 반환
     * @return 클릭 수 / 버튼 노출 수
     */
    public double ctr(){
        return impressions == 0? 0.0 : (double) clicks/impressions;
    }

    @Override
    public String toString(){
        return String.format("노출 횟수 : %d, 클릭 횟수: %d", this.impressions, this.clicks );
    }
}
