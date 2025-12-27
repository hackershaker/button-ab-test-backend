package com.example.buttonabtest.store;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Component;

/**
 * In-memory 통계 관리 클래스.
 */
@Component
public class ButtonStatStore {
    private final Map<Long, ButtonStat> stats = new ConcurrentHashMap<>();

    public ButtonStat get(Long buttonId){
        return stats.computeIfAbsent(buttonId, id -> new ButtonStat());
    }

    public Map<Long, ButtonStat> all(){
        return stats;
    }
}
