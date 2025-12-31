package com.example.buttonabtest.controller;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.buttonabtest.domain.BanditState;
import com.example.buttonabtest.dto.ClickRequest;
import com.example.buttonabtest.dto.MetricResponse;
import com.example.buttonabtest.service.BanditService;
import lombok.AllArgsConstructor;



@AllArgsConstructor
@RestController
@RequestMapping("/experiment")
public class ExperimentController {
    private final BanditService banditService;

    @GetMapping("/select")
    public Map<String, Long> selectButton() {
        Long buttonId = banditService.selectButton();
        return Map.of("buttonId", buttonId);
    }

    @PostMapping("/click")
    public void click(@RequestBody ClickRequest clickRequest) {
        banditService.update(clickRequest.getButtonId(), 1);
    }

    @GetMapping("/state")
    public Map<Long, BanditState> state() {
        return banditService.getStates();
    }

    @GetMapping("/metrics")
    public MetricResponse metrics() {
        return banditService.getMetrics();
    }

}
