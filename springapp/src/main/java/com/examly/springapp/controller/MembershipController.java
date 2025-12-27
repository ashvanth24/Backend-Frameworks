package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;

@RequestMapping("/membership")
public class MembershipController {
    @GetMapping("/{id}")
    public void get(@PathVariable Long id) {}
}
