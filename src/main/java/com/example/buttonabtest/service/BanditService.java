package com.example.buttonabtest.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.springframework.stereotype.Service;
import com.example.buttonabtest.domain.BanditState;
import com.example.buttonabtest.domain.MetricState;
import com.example.buttonabtest.dto.ButtonMetricDto;
import com.example.buttonabtest.dto.MetricResponse;
import com.example.buttonabtest.store.ButtonStatStore;

@Service
public class BanditService {
    private final double epsilon = 1.0;

    private final Map<Long, BanditState> banditMap = new HashMap<>();
    private final Random random = new Random();

    private final ButtonStatStore store;

    private final Map<Long, MetricState> metricMap = new HashMap<>();

    public BanditService(ButtonStatStore store) {
        this.store = store;
        banditMap.put(1L, new BanditState());
        banditMap.put(2L, new BanditState());
        banditMap.put(3L, new BanditState());

        metricMap.put(1L, new MetricState());
        metricMap.put(2L, new MetricState());
        metricMap.put(3L, new MetricState());
    }

    /**
     * 사용자가 버튼을 눌렀을 때 e-greedy 방식으로 버튼을 선정. bandit용 버튼과 metric용 버튼에 노출 수를 추가.
     */
    public Long selectButton() {
        Long selectedButtonId;
        if (random.nextDouble() < epsilon) {
            selectedButtonId = getRandomButtonId();
        } else {
            selectedButtonId = getBestButtonId();
        }
        banditMap.get(selectedButtonId).buttonExposure();
        metricMap.get(selectedButtonId).recordImpression();
        return selectedButtonId;
    }

    public void clickButton(Long buttonId) {
        BanditState buttonStat = banditMap.get(buttonId);
    }

    private Long getRandomButtonId() {
        List<Long> keys = new ArrayList<>(banditMap.keySet());
        return keys.get(random.nextInt(keys.size()));
    }

    /**
     * estimatedCtr 값이 가장 큰 Button의 id값을 반환
     */
    private Long getBestButtonId() {
        return banditMap.entrySet().stream()
                .max(Comparator.comparingDouble(e -> e.getValue().getEstimatedCtr())).get()
                .getKey();
    }

    public void update(Long buttonId, int reward) {
        banditMap.get(buttonId).update(reward);
        metricMap.get(buttonId).recordClick(reward == 1);

        double bestCtrSoFar =
                metricMap.values().stream().mapToDouble(MetricState::getCtr).max().orElse(0.0);

        double selectedCtr = metricMap.get(buttonId).getCtr();

        double regret = bestCtrSoFar - selectedCtr;
        metricMap.get(buttonId).addRegret(regret);
    }

    public Map<Long, BanditState> getStates() {
        return banditMap;
    }

    public MetricResponse getMetrics() {
        List<ButtonMetricDto> buttonMetrics = metricMap.entrySet().stream()
                .map(e -> new ButtonMetricDto(e.getKey(), e.getValue().getImpressions(),
                        e.getValue().getClicks(), e.getValue().getCtr(),
                        e.getValue().getCumulativeRegret()))
                .toList();

        int totalImpressions =
                metricMap.values().stream().mapToInt(MetricState::getImpressions).sum();

        int totalClicks = metricMap.values().stream().mapToInt(MetricState::getClicks).sum();

        double totalCtr = totalImpressions == 0 ? 0.0 : totalClicks / totalImpressions;

        long bestButtonId = metricMap.entrySet().stream()
                .max(Comparator.comparingDouble(e -> e.getValue().getCtr())).map(Map.Entry::getKey)
                .orElse(-1L);

        return new MetricResponse(buttonMetrics, totalCtr, bestButtonId);
    }
}
