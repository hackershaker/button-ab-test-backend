package com.example.buttonabtest.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.example.buttonabtest.domain.BanditState;
import com.example.buttonabtest.store.ButtonStatStore;

@Service
public class BanditService {
    private final double epsilon = 0.1;

    private final Map<Long, BanditState> banditMap = new HashMap<>();
    private final Random random = new Random();

    private final ButtonStatStore store;

    public BanditService(ButtonStatStore store){
        this.store = store;
        banditMap.put(1L, new BanditState());
        banditMap.put(2L, new BanditState());
        banditMap.put(3L, new BanditState());
    }

    public Long selectButton(){
        Long selectedButtonId;
        if(random.nextDouble() < epsilon){
            selectedButtonId = getRandomButtonId();
        } else {
            selectedButtonId = getBestButtonId();
        }
        banditMap.get(selectedButtonId).buttonExposure();
        return selectedButtonId;
    }

    public void clickButton(Long buttonId){
        BanditState buttonStat = banditMap.get(buttonId);

    }

    private Long getRandomButtonId(){
        List<Long> keys = new ArrayList<>(banditMap.keySet());
        return keys.get(random.nextInt(keys.size()));
    }

    /**
     * estimatedCtr 값이 가장 큰 Button의 id값을 반환
     */
    private Long getBestButtonId(){
        return banditMap.entrySet().stream().max(Comparator.comparingDouble(e -> e.getValue().getEstimatedCtr())).get().getKey();
    }

    public void update(Long buttonId, int reward){
        banditMap.get(buttonId).update(reward);
    }

    public Map<Long, BanditState> getStates(){
        return banditMap;
    }
}
