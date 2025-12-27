package com.example.buttonabtest.domain;

import lombok.Getter;

@Getter
public class Button {
    private Long id;
    private String name;

    public Button(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}
