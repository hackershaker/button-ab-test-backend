package com.example.buttonabtest.dto;

import java.util.List;

public record MetricResponse(List<ButtonMetricDto> buttons, double totalCtr, long bestButtonId) {

}
