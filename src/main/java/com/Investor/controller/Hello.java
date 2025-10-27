package com.Investor.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {
  @GetMapping("/")
  public String hello() {
    return "Hello, World!";
  }

  @GetMapping("/healthz")
  public String healthCheck() {
    return "OK";
  }
}
