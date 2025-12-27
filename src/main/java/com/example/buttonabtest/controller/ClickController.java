package com.example.buttonabtest.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.buttonabtest.dto.ClickRequest;
import com.example.buttonabtest.store.ButtonStat;
import com.example.buttonabtest.store.ButtonStatStore;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class ClickController {
    private final ButtonStatStore store;

    public ClickController(ButtonStatStore store){
        this.store = store;
    }

    @PostMapping("/click")
    public void click(@RequestBody ClickRequest request) {
        ButtonStat stat = store.get(request.getButtonId());
        stat.impression();
        stat.click();
        System.out.println(stat);
    }
    
}
