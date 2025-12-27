package com.example.buttonabtest.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.buttonabtest.domain.Button;

/**
 * 서버가 어떤 버튼들을 가지고 있는지 확인하는 컨트롤러
 */
@RestController
@RequestMapping("/buttons")
public class ButtonController {
    private final List<Button> buttons = List.of(
        new Button(1L, "Red Button"),
        new Button(2L, "Blue Button"),
        new Button(3L, "Green Button")
    );

    @GetMapping
    public List<Button> getButtons() {
        return buttons;
    }
    
}
